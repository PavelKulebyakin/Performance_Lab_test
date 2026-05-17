import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.stream.Collectors;

import com.fasterxml.jackson.databind.*;
import com.fasterxml.jackson.databind.node.*;

public class task3 {
    private static void fill(ArrayNode testsArray, Map<JsonNode, JsonNode> map) {
        for (JsonNode node : testsArray) {
            ObjectNode test = (ObjectNode) node;
            JsonNode id = test.get("id");
            if (map.containsKey(id)) {
                test.set("value", map.get(id));
            }
            JsonNode values = test.get("values");
            if (values != null && values.isArray()) {
                fill((ArrayNode) values, map);
            }
        }
    }

    public static void main(String[] args) throws IOException {
        String valuesPath = args[0];
        String testsPath = args[1];
        String reportPath = args[2];

        ObjectMapper mapper = new ObjectMapper();

        String valuesJson = Files.readString(Path.of(valuesPath));
        String testsJson = Files.readString(Path.of(testsPath));

        JsonNode valuesRoot = mapper.readTree(valuesJson);

        Map<JsonNode, JsonNode> valuesMap =  valuesRoot.get("values").valueStream().collect(Collectors.toMap(
                item -> item.get("id"),
                item -> item.get("value")
        ));

        JsonNode root = mapper.readTree(testsJson);

        ArrayNode testsArray = (ArrayNode) root.get("tests");
        fill(testsArray, valuesMap);

        mapper.writerWithDefaultPrettyPrinter().writeValue(new File(reportPath), root);
    }
}
