package it.unibo.towerdefense.commons;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Loader for Tiled JSON maps (simplified without external libraries).
 */
public class MapLoader {

    /**
     * Loads map data from JSON file.
     * @param filePath path to the JSON file
     * @return MapData object
     * @throws IOException if file cannot be read
     */
    public MapData loadMap(String filePath) throws IOException {
        String content = new String(Files.readAllBytes(Paths.get(filePath)));
        MapData mapData = new MapData();

        mapData.setWidth(extractInt(content, "width", 20));
        mapData.setHeight(extractInt(content, "height", 10));

        List<Layer> layers = extractLayers(content);
        mapData.setLayers(layers);

        return mapData;
    }

    private int extractInt(String json, String field, int fallback) {
        Pattern p = Pattern.compile(String.format("\\\"%s\\\"\\s*\\:\\s*(\\d+)", field));
        Matcher m = p.matcher(json);
        if (m.find()) {
            return Integer.parseInt(m.group(1));
        }
        return fallback;
    }

    private String extractString(String json, String field) {
        Pattern p = Pattern.compile(String.format("\\\"%s\\\"\\s*\\:\\s*\\\"([^\\\"]*)\\\"", field));
        Matcher m = p.matcher(json);
        return m.find() ? m.group(1) : null;
    }

    private List<Layer> extractLayers(String json) {
        List<Layer> layers = new ArrayList<>();

        Pattern layersArray = Pattern.compile("\\\"layers\\\"\\s*\\:\\s*\\[(.*)\\]", Pattern.DOTALL);
        Matcher mArray = layersArray.matcher(json);
        if (!mArray.find()) {
            return layers;
        }

        String group = mArray.group(1);

        Pattern layerPattern = Pattern.compile("\\{(.*?)\\}", Pattern.DOTALL);
        Matcher layerMatcher = layerPattern.matcher(group);

        while (layerMatcher.find()) {
            String layerJson = layerMatcher.group();
            String name = extractString(layerJson, "name");
            String type = extractString(layerJson, "type");
            List<Integer> data = extractData(layerJson);

            if (name != null && type != null && data != null) {
                Layer layer = new Layer();
                layer.setName(name);
                layer.setType(type);
                layer.setData(data);
                layers.add(layer);
            }
        }

        return layers;
    }

    private List<Integer> extractData(String layerJson) {
        Pattern dataPattern = Pattern.compile("\\\"data\\\"\\s*\\:\\s*\\[(.*?)\\]", Pattern.DOTALL);
        Matcher dataMatcher = dataPattern.matcher(layerJson);
        if (!dataMatcher.find()) {
            return null;
        }

        String dataBody = dataMatcher.group(1);
        String[] values = dataBody.replaceAll("\\s", "").split(",");
        List<Integer> parsed = new ArrayList<>();

        for (String v : values) {
            if (v.isEmpty()) continue;
            try {
                parsed.add(Integer.parseInt(v));
            } catch (NumberFormatException e) {
                // ignore malformed
            }
        }

        return parsed;
    }

    /**
     * Extracts path coordinates from map data.
     * Assumes layer "Path" with data array where 1 = path, 0 = empty.
     * @param mapData the loaded map data
     * @return list of [x,y] coordinates for the path
     */
    public List<int[]> extractPath(MapData mapData) {
        List<int[]> path = new ArrayList<>();
        if (mapData.getLayers() == null) {
            return path;
        }

        for (Layer layer : mapData.getLayers()) {
            if ("Path".equals(layer.getName()) && "tilelayer".equals(layer.getType())) {
                List<Integer> data = layer.getData();
                if (data == null) continue;
                int width = mapData.getWidth();

                for (int i = 0; i < data.size(); i++) {
                    if (data.get(i) == 1) {
                        int x = i % width;
                        int y = i / width;
                        path.add(new int[]{x, y});
                    }
                }
                break;
            }
        }

        return path;
    }
}
