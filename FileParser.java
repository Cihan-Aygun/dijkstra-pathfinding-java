import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class FileParser {
    public Graph createGraphFromFiles() { return createGraphFromFiles(Path.of(".")); }

    private List<String[]> rows(Path path) throws IOException {
        List<String[]> result = new ArrayList<>();
        List<String> lines = Files.readAllLines(path, StandardCharsets.UTF_8);
        if (lines.isEmpty()) throw new IllegalArgumentException("Empty file: " + path);
        for (String line : lines.subList(1, lines.size())) {
            if (!line.isBlank()) result.add(line.split(";", -1));
        }
        return result;
    }

    public Graph createGraphFromFiles(Path folder) {
        Graph graph = new Graph();
        try {
            for (String[] p : rows(folder.resolve("Stop.txt")))
                graph.addStop(new Stop(Integer.parseInt(p[0]), p[1].trim(), Double.parseDouble(p[2].replace(',', '.')), Double.parseDouble(p[3].replace(',', '.'))));
            for (String[] p : rows(folder.resolve("Line.txt"))) graph.addLineName(Integer.parseInt(p[0]), p[1].trim());
            Map<String, Integer> distances = new HashMap<>();
            for (String[] p : rows(folder.resolve("Distance.txt"))) {
                int value = Integer.parseInt(p[2]);
                if (value <= 0) throw new IllegalArgumentException("Distance must be positive");
                distances.put(p[0] + "-" + p[1], value);
            }
            List<String[]> trips = rows(folder.resolve("Trip.txt"));
            trips.sort(Comparator.comparingInt((String[] p) -> Integer.parseInt(p[0]))
                    .thenComparingInt(p -> Integer.parseInt(p[1])).thenComparingInt(p -> Integer.parseInt(p[2])));
            Integer previous = null;
            String previousLine = "";
            for (String[] p : trips) {
                int line = Integer.parseInt(p[0]), stop = Integer.parseInt(p[3]);
                String key = line + "-" + p[1];
                if (previous != null && key.equals(previousLine)) {
                    Integer distance = distances.get(previous + "-" + stop);
                    if (distance == null) distance = distances.get(stop + "-" + previous);
                    if (distance == null) throw new IllegalArgumentException("Missing distance: " + previous + " -> " + stop);
                    graph.addEdge(previous, stop, distance, line);
                }
                previous = stop;
                previousLine = key;
            }
        } catch (IOException e) {
            throw new UncheckedIOException("Network files could not be read", e);
        } catch (IndexOutOfBoundsException | NumberFormatException e) {
            throw new IllegalArgumentException("Invalid network data", e);
        }
        return graph;
    }
}
