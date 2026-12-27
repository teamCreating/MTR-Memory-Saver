package site.benli06;

import java.nio.file.Files;
import java.nio.file.Path;
import net.fabricmc.loader.api.FabricLoader;
import net.fabricmc.loader.api.metadata.ModOrigin;

/** Resolves the original release JAR through Fabric's Java 17-compatible loader API. */
final class LoadedMtr {
    private LoadedMtr() {}

    static Path jar() {
        var mod = FabricLoader.getInstance().getModContainer("mtr").orElseThrow(
                () -> new IllegalStateException("MTR is not available during compatibility verification"));
        var origin = mod.getOrigin();
        if (origin.getKind() != ModOrigin.Kind.PATH || origin.getPaths().size() != 1) {
            throw new IllegalStateException("The MTR installation must originate from one release JAR");
        }
        Path jar = origin.getPaths().get(0);
        if (!Files.isRegularFile(jar)) {
            throw new IllegalStateException("The MTR installation must originate from one release JAR");
        }
        return jar;
    }
}
