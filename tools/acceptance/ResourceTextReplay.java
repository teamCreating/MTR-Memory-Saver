import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Arrays;
import java.util.function.Function;
import java.util.regex.Pattern;
import java.util.zip.ZipFile;
import site.benli06.CompressedResourceTextCache;
import site.benli06.SegmentedResourceText;

/** Isolated adjacent-read replay. Does not simulate Minecraft's lookup order or model parsing. */
public final class ResourceTextReplay {
    private static final Pattern TEXT = Pattern.compile("(?i).*\\.(obj|json|bbmodel|mtl)");

    public static void main(String[] args) throws IOException {
        if (args.length != 1) throw new IllegalArgumentException("Expected a resource pack directory");
        long start = System.nanoTime(), units = 0, checksum = 0;
        int files = 0;
        try (var paths = Files.list(Path.of(args[0]))) {
            for (Path path : paths.sorted().toList()) {
                if (!path.toString().endsWith(".zip")) continue;
                try (var zip = new ZipFile(path.toFile())) {
                    var entries = zip.entries();
                    while (entries.hasMoreElements()) {
                        var entry = entries.nextElement();
                        if (!TEXT.matcher(entry.getName()).matches()) continue;
                        String key = path + "/" + entry.getName();
                        Function<String, String> reader = ignored -> {
                            try (var in = zip.getInputStream(entry)) {
                                return SegmentedResourceText.read(in, StandardCharsets.UTF_8);
                            } catch (IOException error) {
                                throw new UncheckedIOException(error);
                            }
                        };
                        String first = CompressedResourceTextCache.get(key, reader);
                        String again = CompressedResourceTextCache.get(key, reader);
                        if (!first.equals(again)) throw new AssertionError(key);
                        files++;
                        units += first.length();
                        checksum = 31 * checksum + again.hashCode();
                    }
                }
            }
        }
        long[] activity = CompressedResourceTextCache.activity();
        long[] budget = CompressedResourceTextCache.budgetStatistics();
        if (files == 0 || activity[0] + activity[1] != files * 2L || activity[5] != 0 ||
                activity[6] != 0 || budget[2] > budget[0]) throw new AssertionError("Invalid replay");
        System.out.printf("files=%d units=%d checksum=%d activity=%s budget=%s elapsedMs=%d%n",
                files, units, checksum, Arrays.toString(activity), Arrays.toString(budget),
                (System.nanoTime() - start) / 1_000_000);
    }
}
