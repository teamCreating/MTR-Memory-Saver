package site.benli06;

import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.metadata.ModOrigin;

final class LoadedMtr {
    private LoadedMtr() {}

    static Path jar() {
        var mod = FabricLoader.getInstance().getModContainer("mtr").orElseThrow(
                () -> new IllegalStateException("MTR is not available during compatibility verification"));
        var origin = mod.getOrigin();
        if (origin.getKind() != ModOrigin.Kind.PATH || origin.getPaths().size() != 1
                || !Files.isRegularFile(origin.getPaths().getFirst())) {
            throw new IllegalStateException("The MTR installation must originate from one release JAR");
        }
        return origin.getPaths().getFirst();
    }
}
