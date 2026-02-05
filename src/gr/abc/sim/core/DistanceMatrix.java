package gr.abc.sim.core;

import gr.abc.sim.model.City;

import java.util.HashMap;
import java.util.Map;

public class DistanceMatrix {

    private final Map<String, Integer> distancesKm = new HashMap<>();

    private String key(City a, City b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("City cannot be null");
        }
        String n1 = a.getName().trim().toLowerCase();
        String n2 = b.getName().trim().toLowerCase();

        // symmetric key
        return (n1.compareTo(n2) <= 0) ? (n1 + "|" + n2) : (n2 + "|" + n1);
    }

    public void putDistance(City a, City b, int km) {
        if (km < 0) throw new IllegalArgumentException("Distance cannot be negative");
        distancesKm.put(key(a, b), km);
    }

    public boolean hasDistance(City a, City b) {
        if (a == null || b == null) return false;
        if (a.getName().equalsIgnoreCase(b.getName())) return true;
        return distancesKm.containsKey(key(a, b));
    }

    public int getDistance(City a, City b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("City cannot be null");
        }
        if (a.getName().equalsIgnoreCase(b.getName())) return 0;

        Integer km = distancesKm.get(key(a, b));
        if (km == null) {
            throw new IllegalArgumentException("No distance found between " + a + " and " + b);
        }
        return km;
    }
}
