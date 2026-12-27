package site.benli06;

import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraftforge.fml.loading.FMLLoader;

final class LoadedMtr {
    private LoadedMtr() {}

    static Path jar() {
        var mods = FMLLoader.getLoadingModList();
        var mtr = mods == null ? null : mods.getModFileById("mtr");
        if (mtr == null) {
            throw new IllegalStateException("MTR is not available during compatibility verification");
        }
        Path jar = mtr.getFile().getFilePath();
        if (!Files.isRegularFile(jar)) {
            throw new IllegalStateException("The MTR installation must originate from one release JAR");
        }
        return jar;
    }
}
