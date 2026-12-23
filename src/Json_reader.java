import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.IOException;
import java.util.List;
import java.util.Map;

public final class Json_reader {
    private static final ObjectMapper MAPPER = new ObjectMapper();

    private Json_reader() {
    }

    public static List<Map<String, Object>> lire(String chemin) throws IOException {
        return MAPPER.readValue(
                new java.io.File(chemin),
                new TypeReference<List<Map<String, Object>>>() {
                });
    }
}