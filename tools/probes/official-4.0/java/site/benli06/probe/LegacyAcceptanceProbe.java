package site.benli06.probe;

import com.mojang.blaze3d.systems.RenderSystem;
import dev.abenli.probeio.AtomicSnapshot;
import java.io.IOException;
import java.lang.management.ManagementFactory;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.time.OffsetDateTime;
import java.util.ArrayDeque;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mtr.core.data.TransportMode;
import org.mtr.libraries.com.google.gson.JsonNull;
import org.mtr.libraries.com.google.gson.JsonObject;
import org.mtr.libraries.com.google.gson.JsonParser;
import org.mtr.mod.client.CustomResourceLoader;

/** Independent observations for either stock MTR 4.0.5 or MTR with Memory Saver. */
public final class LegacyAcceptanceProbe implements ClientModInitializer {
    private static final Logger LOGGER = LogManager.getLogger(LegacyAcceptanceProbe.class);
    private static final long PID = ProcessHandle.current().pid();
    private static final Object EPOCH_LOCK = new Object();
    private static final ThreadLocal<ArrayDeque<Long>> RELOADS = ThreadLocal.withInitial(ArrayDeque::new);
    private static long started, completed, lastCompleted, epochWriteErrors;

    private final boolean controlEnabled = Boolean.getBoolean("mtr.memory.acceptance.control");
    private final Set<UUID> handledRequests = new HashSet<>();
    private long lastSample;
    private boolean requestInFlight;
    private boolean reportedFailure;

    @Override public void onInitializeClient() {
        ClientTickEvents.END_CLIENT_TICK.register(this::sample);
    }

    private void sample(Minecraft client) {
        long now = System.nanoTime();
        if (lastSample != 0 && now - lastSample < TimeUnit.SECONDS.toNanos(1)) return;
        lastSample = now;
        try {
            Path directory = directory(client);
            JsonObject value = envelope(now);
            value.addProperty("in_world", client.level != null);
            value.addProperty("paused", client.isPaused());
            value.addProperty("title_screen", client.screen instanceof TitleScreen);
            value.addProperty("overlay", client.getOverlay() != null);
            if (client.level == null) value.add("game_time", JsonNull.INSTANCE);
            else value.addProperty("game_time", client.level.getGameTime());
            if (client.screen == null) value.add("screen", JsonNull.INSTANCE);
            else value.addProperty("screen", client.screen.getClass().getName());

            var memory = ManagementFactory.getMemoryMXBean().getHeapMemoryUsage();
            JsonObject heap = new JsonObject();
            heap.addProperty("used_bytes", memory.getUsed());
            heap.addProperty("committed_bytes", memory.getCommitted());
            heap.addProperty("max_bytes", memory.getMax());
            value.add("heap", heap);

            synchronized (EPOCH_LOCK) {
                value.add("resource_epochs", epochState());
                value.addProperty("epoch_write_errors", epochWriteErrors);
                boolean settled = started == completed && completed > 0 && client.getOverlay() == null
                        && epochWriteErrors == 0;
                value.addProperty("native_settled", settled);
                if (settled) {
                    Set<String> ids = new HashSet<>();
                    int[] declarations = {0};
                    for (TransportMode mode : TransportMode.values()) {
                        CustomResourceLoader.iterateVehicles(mode, vehicle -> {
                            ids.add(vehicle.getId());
                            declarations[0]++;
                        });
                    }
                    value.addProperty("registered_count", ids.size());
                    value.addProperty("registered_declarations", declarations[0]);
                } else {
                    value.add("registered_count", JsonNull.INSTANCE);
                    value.add("registered_declarations", JsonNull.INSTANCE);
                }
            }
            AtomicSnapshot.write(directory.resolve("legacy-native-observer.json"), value + "\n");
            if (controlEnabled) handleControl(client, directory, value);
            reportedFailure = false;
        } catch (Exception failure) {
            if (!reportedFailure) LOGGER.error("Cannot record legacy acceptance observation", failure);
            reportedFailure = true;
        }
    }

    public static void reloadStarted() {
        synchronized (EPOCH_LOCK) {
            long sequence = ++started;
            RELOADS.get().addLast(sequence);
            writeEpoch("start", sequence);
        }
    }

    public static void reloadReturned() {
        synchronized (EPOCH_LOCK) {
            ArrayDeque<Long> calls = RELOADS.get();
            Long sequence = calls.pollLast();
            if (calls.isEmpty()) RELOADS.remove();
            if (sequence != null) {
                completed++;
                lastCompleted = sequence;
            }
            writeEpoch("return", sequence);
        }
    }

    private static void writeEpoch(String phase, Long sequence) {
        JsonObject event = envelope(System.nanoTime());
        event.addProperty("phase", phase);
        if (sequence == null) event.add("sequence", JsonNull.INSTANCE);
        else event.addProperty("sequence", sequence);
        event.addProperty("thread_id", Thread.currentThread().getId());
        event.addProperty("render_thread", RenderSystem.isOnRenderThread());
        event.add("resource_epochs", epochState());
        try {
            append(directory(Minecraft.getInstance()).resolve("legacy-resource-epochs.jsonl"), event);
        } catch (Exception failure) {
            epochWriteErrors++;
            LOGGER.error("Cannot record legacy resource reload epoch", failure);
        }
    }

    private static JsonObject epochState() {
        JsonObject value = new JsonObject();
        value.addProperty("started", started);
        value.addProperty("completed", completed);
        value.addProperty("in_flight", started - completed);
        value.addProperty("last_completed_sequence", lastCompleted);
        return value;
    }

    private void handleControl(Minecraft client, Path directory, JsonObject sample) throws IOException {
        Path input = directory.resolve("control-request.json");
        if (!Files.isRegularFile(input)) return;
        JsonObject request = JsonParser.parseString(Files.readString(input)).getAsJsonObject();
        UUID id = UUID.fromString(request.get("id").getAsString());
        if (!handledRequests.add(id)) return;
        String action = request.get("action").getAsString();
        Path events = directory.resolve("control-events.jsonl");
        if (requestInFlight) {
            controlEvent(events, id, action, "rejected", sample, "Another control request is in flight");
            return;
        }
        if (!action.equals("reload") && !action.equals("shutdown") && !action.equals("audit_text")) {
            controlEvent(events, id, action, "rejected", sample, "Unknown control action");
            return;
        }
        if (!action.equals("shutdown") && !canReload(client, request, sample)) {
            controlEvent(events, id, action, "rejected", sample, "Expected a settled title screen or world and exact registered count");
            return;
        }
        controlEvent(events, id, action, "requested", sample, null);
        requestInFlight = true;
        try {
            if (action.equals("reload")) {
                client.reloadResourcePacks().whenComplete((ignored, failure) ->
                        client.execute(() -> finishControl(events, id, action, sample, failure)));
            } else if (action.equals("audit_text")) {
                JsonObject result = LegacyTextAudit.check(request);
                controlEvent(events, id, action, "completed", sample, result.toString());
                requestInFlight = false;
            } else {
                client.stop();
                finishControl(events, id, action, sample, null);
            }
        } catch (Exception failure) {
            finishControl(events, id, action, sample, failure);
        }
    }

    private static boolean canReload(Minecraft client, JsonObject request, JsonObject sample) {
        return sample.get("native_settled").getAsBoolean() && !client.isPaused()
                && (client.screen instanceof TitleScreen || client.level != null && client.screen == null)
                && request.has("expected_count") && request.get("expected_count").getAsInt() > 0
                && sample.get("registered_count").getAsInt() == request.get("expected_count").getAsInt();
    }

    private void finishControl(Path events, UUID id, String action, JsonObject sample, Throwable failure) {
        try {
            controlEvent(events, id, action, failure == null ? "completed" : "failed", sample,
                    failure == null ? null : failure.toString());
        } catch (IOException writeFailure) {
            LOGGER.error("Cannot record legacy acceptance control result", writeFailure);
        } finally {
            requestInFlight = false;
        }
    }

    private static void controlEvent(Path events, UUID id, String action, String status, JsonObject sample, String detail)
            throws IOException {
        JsonObject event = envelope(System.nanoTime());
        event.addProperty("id", id.toString());
        event.addProperty("action", action);
        event.addProperty("status", status);
        event.add("sample_timestamp", sample.get("timestamp"));
        event.add("sample_game_time", sample.get("game_time"));
        event.add("sample_registered_count", sample.get("registered_count"));
        event.add("sample_native_epoch", sample.getAsJsonObject("resource_epochs").get("last_completed_sequence"));
        if (detail != null) event.addProperty("detail", detail);
        append(events, event);
    }

    private static JsonObject envelope(long now) {
        JsonObject value = new JsonObject();
        value.addProperty("schema_version", 1);
        value.addProperty("timestamp", OffsetDateTime.now().toString());
        value.addProperty("monotonic_nanos", now);
        value.addProperty("pid", PID);
        return value;
    }

    private static Path directory(Minecraft client) throws IOException {
        return Files.createDirectories(client.gameDirectory.toPath().resolve("game-probe"));
    }

    private static void append(Path file, JsonObject value) throws IOException {
        Files.writeString(file, value + "\n", StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }
}
