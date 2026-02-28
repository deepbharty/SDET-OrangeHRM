package utilities;

import org.json.JSONObject;

import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public final class TestDataReader {

    private static final Map<String, JSONObject> cache = new HashMap<>();

    private TestDataReader(){}

    private static JSONObject loadJson(String fileName) {

        if(cache.containsKey(fileName)) {
            return cache.get(fileName);
        }

        try {
            String path =
                    "src/test/resources/testdata/" + fileName + ".json";

            String content =
                    new String(Files.readAllBytes(Paths.get(path)));

            JSONObject json = new JSONObject(content);

            cache.put(fileName, json);

            return json;

        } catch (Exception e) {
            throw new RuntimeException("Unable to load JSON file: " + fileName, e);
        }
    }

    public static String get(String keyPath) {

        // Example keyPath: addUser.userRole
        String[] parts = keyPath.split("\\.");

        String fileName = parts[0];
        String fieldKey = parts[1];

        JSONObject json = loadJson(fileName);

        return json
                .getJSONObject(fileName)
                .getString(fieldKey);
    }
}