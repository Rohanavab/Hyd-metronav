package com.rohan.metro.service;

import com.rohan.metro.entity.Connection;
import com.rohan.metro.repository.ConnectionRepository;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class MetroService {

    private final ConnectionRepository connectionRepo;

    public MetroService(ConnectionRepository connectionRepo) {
        this.connectionRepo = connectionRepo;
    }

    public Map<String, Object> findShortestPath(String from, String to) {
        Queue<List<String>> queue = new LinkedList<>();
        Set<String> visited = new HashSet<>();

        queue.add(new ArrayList<>(List.of(from)));
        visited.add(from);

        while (!queue.isEmpty()) {
            List<String> path = queue.poll();
            String current = path.get(path.size() - 1);

            if (current.equals(to)) {
                List<Map<String, String>> segments = buildSegments(path);
                int totalDistance = calculateDistance(path);

                Map<String, Object> result = new HashMap<>();
                result.put("path", path);
                result.put("segments", segments);
                result.put("stops", path.size() - 1);
                result.put("totalDistance", totalDistance + " km");
                return result;
            }

            List<Connection> neighbors = connectionRepo.findByFromStation(current);
            for (Connection c : neighbors) {
                if (!visited.contains(c.getToStation())) {
                    visited.add(c.getToStation());
                    List<String> newPath = new ArrayList<>(path);
                    newPath.add(c.getToStation());
                    queue.add(newPath);
                }
            }
        }

        Map<String, Object> notFound = new HashMap<>();
        notFound.put("error", "No path found between " + from + " and " + to);
        return notFound;
    }

    private List<Map<String, String>> buildSegments(List<String> path) {
        List<Map<String, String>> segments = new ArrayList<>();
        for (int i = 0; i < path.size() - 1; i++) {
            String from = path.get(i);
            String to = path.get(i + 1);
            List<Connection> conns = connectionRepo.findByFromStationAndToStation(from, to);
            String line = conns.isEmpty() ? "UNKNOWN" : conns.get(0).getLine();

            Map<String, String> segment = new HashMap<>();
            segment.put("from", from);
            segment.put("to", to);
            segment.put("line", line);
            segments.add(segment);
        }
        return segments;
    }

    private int calculateDistance(List<String> path) {
        int total = 0;
        for (int i = 0; i < path.size() - 1; i++) {
            List<Connection> conns = connectionRepo.findByFromStationAndToStation(path.get(i), path.get(i + 1));
            if (!conns.isEmpty()) total += conns.get(0).getDistance();
        }
        return total;
    }

    public List<String> getAllStations() {
        return connectionRepo.findAll()
                .stream()
                .map(Connection::getFromStation)
                .distinct()
                .sorted()
                .collect(Collectors.toList());
    }
}