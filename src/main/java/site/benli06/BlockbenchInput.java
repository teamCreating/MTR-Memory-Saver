package site.benli06;

import java.io.IOException;
import java.io.Reader;
import org.mtr.libraries.com.google.gson.JsonArray;
import org.mtr.libraries.com.google.gson.JsonIOException;
import org.mtr.libraries.com.google.gson.JsonObject;
import org.mtr.libraries.com.google.gson.JsonParser;
import org.mtr.libraries.com.google.gson.JsonSyntaxException;
import org.mtr.libraries.com.google.gson.stream.JsonReader;
import org.mtr.libraries.com.google.gson.stream.JsonToken;

/** Project the official vehicle format before creating the native schema objects. */
final class BlockbenchInput {
    private BlockbenchInput() {}

    // Keep the complete input for hashing. Only the DOM handed to the audited
    // BlockbenchModelSchema / BlockbenchElementSchema drops editor-only fields.
    @SuppressWarnings("deprecation")
    static JsonObject read(Reader source) {
        var reader = new JsonReader(source);
        reader.setLenient(true); // JsonParser.parseReader uses lenient input.
        try {
            var model = new JsonObject();
            reader.beginObject();
            while (reader.hasNext()) {
                String key = reader.nextName();
                switch (key) {
                    case "resolution", "outliner", "groups" -> model.add(key, JsonParser.parseReader(reader));
                    case "elements" -> {
                        if (reader.peek() == JsonToken.BEGIN_ARRAY) model.add(key, elements(reader));
                        else model.add(key, JsonParser.parseReader(reader));
                    }
                    default -> reader.skipValue();
                }
            }
            reader.endObject();
            reader.setLenient(false);
            if (reader.peek() != JsonToken.END_DOCUMENT) throw new JsonSyntaxException("Trailing Blockbench data");
            return model;
        } catch (IOException e) { throw new JsonIOException(e); }
    }

    private static JsonArray elements(JsonReader reader) throws IOException {
        var result = new JsonArray();
        reader.beginArray();
        while (reader.hasNext()) {
            if (reader.peek() != JsonToken.BEGIN_OBJECT) {
                result.add(JsonParser.parseReader(reader));
                continue;
            }
            reader.beginObject();
            var element = new JsonObject();
            while (reader.hasNext()) {
                String key = reader.nextName();
                switch (key) {
                    case "name", "inflate", "uuid", "from", "to", "shade", "mirror_uv",
                            "rotation", "origin", "uv_offset" -> element.add(key, JsonParser.parseReader(reader));
                    default -> reader.skipValue();
                }
            }
            reader.endObject();
            result.add(element);
        }
        reader.endArray();
        return result;
    }
}
