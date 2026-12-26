package local.replay;

import java.nio.file.*;
import java.time.Instant;
import java.util.List;
import net.minecraft.client.Minecraft;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.client.event.ClientTickEvent;

@Mod("replay_control")
public class Driver {
    private int round;
    private boolean busy, done;
    private long since;
    public Driver() {
        NeoForge.EVENT_BUS.addListener(this::onTick);
        record("initialized");
    }
    private void record(String event) {
        Runtime r = Runtime.getRuntime();
        try {
            Files.writeString(Path.of("events.tsv"), Instant.now()+"\t"+round+"\t"+event+"\t"+
                (r.totalMemory()-r.freeMemory())+"\t"+r.totalMemory()+"\t"+r.maxMemory()+"\n",
                StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } catch(Exception e) { throw new IllegalStateException(e); }
    }
    private void onTick(ClientTickEvent.Post event) {
        Minecraft mc = Minecraft.getInstance();
        if (done || busy) return;
        if (mc.level==null || mc.player==null || mc.screen!=null || mc.getOverlay()!=null || mc.isPaused()) {
            since=0; return;
        }
        long now=System.nanoTime();
        if (since==0) { since=now; record("playable"); return; }
        if (now-since < 15_000_000_000L) return;
        List<String> packs=mc.getResourcePackRepository().getSelectedIds().stream().filter(s->s.startsWith("file/")).toList();
        try {
            Files.write(Path.of("packs-"+round+".txt"),packs);
            if (!packs.equals(Files.readAllLines(Path.of("expected.txt")))) {
                done=true; record("pack_mismatch"); mc.stop(); return;
            }
        } catch(Exception e) { throw new IllegalStateException(e); }
        record("settled");
        if (round==10 || Files.exists(Path.of("stop.request"))) {
            done=true; record("shutdown"); mc.stop(); return;
        }
        busy=true; since=0; round++; record("requested");
        mc.reloadResourcePacks().whenComplete((v,err)->mc.execute(()->{
            if (err!=null) { record("failed"); err.printStackTrace(); done=true; mc.stop(); }
            else { record("completed"); busy=false; }
        }));
    }
}
