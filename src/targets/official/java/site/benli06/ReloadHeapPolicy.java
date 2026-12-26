package site.benli06;

import com.sun.management.HotSpotDiagnosticMXBean;
import com.sun.management.VMOption;
import java.lang.management.ManagementFactory;
import org.mtr.MTR;

/** Let an existing G1 collection return unused regions during a large reload.
 * Never request a collection, touch heap limits, or replace launcher tuning.
 */
public final class ReloadHeapPolicy {
    private static final String FREE = "MaxHeapFreeRatio";
    private static final String TARGET = "40";
    private static String restored;
    private static volatile boolean unavailable;

    private ReloadHeapPolicy() {}

    public static void duringRegistration(Runnable register) {
        if (unavailable || Boolean.getBoolean("mtr.memory.disableHeapTrim")) {
            register.run();
            return;
        }
        Runnable restore = null;
        try {
            restore = enter(ManagementFactory.getPlatformMXBean(HotSpotDiagnosticMXBean.class));
        } catch (LinkageError | RuntimeException unsupported) {
            unavailable = true;
            MTR.LOGGER.info("MTR heap policy unavailable, keeping VM settings", unsupported);
        }
        try {
            register.run();
        } finally {
            if (restore != null) restore.run();
        }
    }

    static synchronized Runnable enter(HotSpotDiagnosticMXBean vm) {
        if (vm == null || !Boolean.parseBoolean(vm.getVMOption("UseG1GC").getValue())) return null;
        var min = vm.getVMOption("MinHeapFreeRatio");
        var max = vm.getVMOption(FREE);
        // After restoration HotSpot marks the value as MANAGEMENT, even if back at default.
        if (min.getOrigin() != VMOption.Origin.DEFAULT || Integer.parseInt(min.getValue()) > Integer.parseInt(TARGET)
                || !max.isWriteable() || Integer.parseInt(max.getValue()) <= Integer.parseInt(TARGET)
                || !(max.getOrigin() == VMOption.Origin.DEFAULT ||
                     (max.getOrigin() == VMOption.Origin.MANAGEMENT && max.getValue().equals(restored)))) return null;

        String original = max.getValue();
        vm.setVMOption(FREE, TARGET);
        MTR.LOGGER.info("MTR registration: G1 {} temporarily {} (previous {})", FREE, TARGET, original);
        return () -> restore(vm, original);
    }

    private static synchronized void restore(HotSpotDiagnosticMXBean vm, String original) {
        try {
            if (TARGET.equals(vm.getVMOption(FREE).getValue())) {
                vm.setVMOption(FREE, original);
                restored = original;
                MTR.LOGGER.info("MTR registration: restored G1 {} to {}", FREE, original);
            }
        } catch (RuntimeException error) {
            unavailable = true;
            MTR.LOGGER.warn("Could not restore {} to {}", FREE, original, error);
        }
    }
}
