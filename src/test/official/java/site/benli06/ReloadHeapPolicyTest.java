package site.benli06;

import static org.junit.jupiter.api.Assertions.*;
import com.sun.management.HotSpotDiagnosticMXBean;
import com.sun.management.VMOption;
import java.util.List;
import javax.management.ObjectName;
import org.junit.jupiter.api.Test;

class ReloadHeapPolicyTest {
    private static final class Flags implements HotSpotDiagnosticMXBean {
        boolean g1 = true;
        VMOption max = new VMOption("MaxHeapFreeRatio", "70", true, VMOption.Origin.DEFAULT);
        @Override public VMOption getVMOption(String name) {
            return switch (name) {
                case "UseG1GC" -> new VMOption(name, Boolean.toString(g1), false, VMOption.Origin.ERGONOMIC);
                case "MinHeapFreeRatio" -> new VMOption(name, "40", true, VMOption.Origin.DEFAULT);
                case "MaxHeapFreeRatio" -> max;
                default -> throw new AssertionError(name);
            };
        }
        @Override public void setVMOption(String name, String value) {
            assertEquals("MaxHeapFreeRatio", name);
            max = new VMOption(name, value, true, VMOption.Origin.MANAGEMENT);
        }
        @Override public List<VMOption> getDiagnosticOptions() { throw new AssertionError(); }
        @Override public void dumpHeap(String path, boolean live) { throw new AssertionError(); }
        @Override public ObjectName getObjectName() { throw new AssertionError(); }
    }

    @Test void onlyDefaultG1RatiosAreTemporarilyReduced() {
        var vm = new Flags();
        vm.g1 = false;
        assertNull(ReloadHeapPolicy.enter(vm));
        vm.g1 = true;
        for (int i = 0; i < 2; i++) {
            var restore = ReloadHeapPolicy.enter(vm);
            assertEquals("40", vm.max.getValue());
            assertNull(ReloadHeapPolicy.enter(vm));
            restore.run();
            assertEquals("70", vm.max.getValue());
        }
        var restore = ReloadHeapPolicy.enter(vm);
        vm.setVMOption("MaxHeapFreeRatio", "65");
        restore.run();
        assertEquals("65", vm.max.getValue());
        assertNull(ReloadHeapPolicy.enter(vm));
        vm.max = new VMOption("MaxHeapFreeRatio", "70", true, VMOption.Origin.VM_CREATION);
        assertNull(ReloadHeapPolicy.enter(vm));
    }

    @Test void thirdReaderRequiresBothCpuAndHeapHeadroom() {
        assertEquals(2, ReadAdmission.modelParallelism((3L << 30) - 1, 16));
        assertEquals(2, ReadAdmission.modelParallelism(3L << 30, 7));
        assertEquals(3, ReadAdmission.modelParallelism(3L << 30, 8));
        assertEquals(3, ReadAdmission.modelParallelism(12L << 30, 32));
    }
}
