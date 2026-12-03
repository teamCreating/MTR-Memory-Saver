package site.benli06.probe;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.UUID;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Screenshot;
import org.mtr.MTR;
import org.mtr.libraries.com.google.gson.JsonObject;
import org.mtr.libraries.com.google.gson.JsonParser;

/** Optional acceptance controls for a fresh copied instance. All game calls stay on its client thread. */
final class PackagedClientControl {
    private final HashSet<UUID> seen = new HashSet<>();
    private UUID inFlight;

    void poll(Minecraft client, JsonObject sample) throws IOException {
        Path directory = client.gameDirectory.toPath().resolve("game-probe");
        Path requestPath = directory.resolve("control-request.json");
        if (!Files.isRegularFile(requestPath)) return;
        JsonObject request = JsonParser.parseString(Files.readString(requestPath)).getAsJsonObject();
        UUID id = UUID.fromString(request.get("id").getAsString());
        if (!seen.add(id)) return;
        String action = request.get("action").getAsString();
        Path events = directory.resolve("control-events.jsonl");
        if (inFlight != null) {
            event(events, id, action, "rejected", sample, "Another control request is in flight");
            return;
        }
        if (!action.equals("reload") && !action.equals("screenshot") && !action.equals("shutdown")) {
            event(events, id, action, "rejected", sample, "Unknown control action");
            return;
        }
        if (!action.equals("shutdown") && !settled(client, request, sample)) {
            event(events, id, action, "rejected", sample, "Expected an unpaused, settled world and exact registered count");
            return;
        }
        event(events, id, action, "requested", sample, null);
        inFlight = id;
        try {
            switch (action) {
                case "reload" -> client.reloadResourcePacks().whenComplete((ignored, failure) ->
                        client.execute(() -> completed(events, id, action, sample, null, failure)));
                case "screenshot" -> screenshot(client, events, id, action, sample);
                case "shutdown" -> {
                    client.stop();
                    completed(events, id, action, sample, null, null);
                }
                default -> throw new AssertionError(action);
            }
        } catch (RuntimeException failure) {
            completed(events, id, action, sample, null, failure);
        }
    }

    private static boolean settled(Minecraft client, JsonObject request, JsonObject sample) {
        JsonObject epochs = sample.getAsJsonObject("resource_epochs");
        JsonObject sharing = sample.getAsJsonObject("shared_blockbench");
        JsonObject workspace = sample.getAsJsonObject("text_workspace");
        return client.level != null && !client.isPaused() && client.screen == null && client.getOverlay() == null
                && request.has("expected_count") && request.get("expected_count").getAsInt() > 0
                && sample.get("registered_count").getAsInt() == request.get("expected_count").getAsInt()
                && sample.get("native_settled").getAsBoolean() && sample.get("native_pending").getAsInt() == 0
                && sharing.get("pending").getAsInt() == 0 && sharing.get("outstanding").getAsInt() == 0
                && sharing.get("queued").getAsInt() == 0 && epochs.get("in_flight").getAsInt() == 0
                && epochs.get("completed").getAsInt() > 0 && sample.get("active_read_permits").getAsInt() == 0
                && workspace.get("used_bytes").getAsLong() == 0 && workspace.get("waiting").getAsInt() == 0;
    }

    private void screenshot(Minecraft client, Path events, UUID id, String action, JsonObject sample) {
        String name = "mtr-acceptance-"+id+".png";
        Path output = client.gameDirectory.toPath().resolve("screenshots").resolve(name);
        if (Files.exists(output)) throw new IllegalStateException("Acceptance screenshot already exists");
        Screenshot.grab(client.gameDirectory, name, client.getMainRenderTarget(), message -> client.execute(() -> {
            if (Files.isRegularFile(output)) completed(events, id, action, sample, output.toString(), null);
            else completed(events, id, action, sample, null, new IllegalStateException(message.getString()));
        }));
    }

    private void completed(Path events, UUID id, String action, JsonObject sample, String result, Throwable error) {
        try {
            event(events, id, action, error == null ? "completed" : "failed", sample,
                    error == null ? result : error.toString());
        } catch (IOException failure) {
            MTR.LOGGER.error("Cannot record acceptance control completion", failure);
        } finally {
            inFlight = null;
        }
    }

    private static void event(Path events, UUID id, String action, String status, JsonObject sample, String detail)
            throws IOException {
        JsonObject record = new JsonObject();
        record.addProperty("id", id.toString());
        record.addProperty("action", action);
        record.addProperty("status", status);
        record.addProperty("timestamp", OffsetDateTime.now().toString());
        record.addProperty("monotonic_nanos", System.nanoTime());
        record.addProperty("pid", ProcessHandle.current().pid());
        record.add("sample_timestamp", sample.get("timestamp"));
        record.add("sample_game_time", sample.get("game_time"));
        record.add("sample_registered_count", sample.get("registered_count"));
        record.add("sample_native_epoch", sample.getAsJsonObject("resource_epochs").get("last_completed_sequence"));
        if (detail != null) record.addProperty("detail", detail);
        Files.writeString(events, record + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
