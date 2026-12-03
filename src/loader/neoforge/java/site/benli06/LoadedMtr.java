package site.benli06;

import java.nio.file.Path;
import net.neoforged.fml.loading.LoadingModList;

final class LoadedMtr {
    private LoadedMtr() {}

    static Path jar() {
        var list = LoadingModList.get();
        var file = list == null ? null : list.getModFileById("mtr");
        if (file == null) throw new IllegalStateException("MTR is not available during compatibility verification");
        return file.getFile().getFilePath();
    }
}
