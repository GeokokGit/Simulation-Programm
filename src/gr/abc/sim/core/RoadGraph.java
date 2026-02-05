package gr.abc.sim.core;

import gr.abc.sim.model.City;

import java.util.*;

public class RoadGraph {

    private static class Edge {
        final City to;
        final int km;

        Edge(City to, int km) {
            this.to = to;
            this.km = km;
        }
    }

    private final Map<City, List<Edge>> adj = new HashMap<>();

    public void addCity(City city) {
        adj.computeIfAbsent(city, c -> new ArrayList<>());
    }

    public void addBidirectionalRoad(City a, City b, int km) {
        if (a == null || b == null) throw new IllegalArgumentException("City cannot be null");
        if (km <= 0) throw new IllegalArgumentException("Road distance must be positive");

        addCity(a);
        addCity(b);
        adj.get(a).add(new Edge(b, km));
        adj.get(b).add(new Edge(a, km));
    }

    public int shortestDistanceKm(City source, City target) {
        if (source.equals(target)) return 0;
        if (!adj.containsKey(source) || !adj.containsKey(target)) {
            throw new IllegalArgumentException("City not found in graph");
        }

        Map<City, Integer> dist = new HashMap<>();
        for (City c : adj.keySet()) dist.put(c, Integer.MAX_VALUE);
        dist.put(source, 0);

        PriorityQueue<City> pq = new PriorityQueue<>(Comparator.comparingInt(dist::get));
        pq.add(source);

        while (!pq.isEmpty()) {
            City current = pq.poll();
            int currentDist = dist.get(current);

            if (current.equals(target)) return currentDist;

            for (Edge e : adj.get(current)) {
                int nd = currentDist + e.km;
                if (nd < dist.get(e.to)) {
                    dist.put(e.to, nd);
                    pq.remove(e.to);
                    pq.add(e.to);
                }
            }
        }

        throw new IllegalArgumentException("No path between " + source + " and " + target);
    }
}