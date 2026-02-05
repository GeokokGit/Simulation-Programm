package gr.abc.sim.core;

public class SimulationConfig {

    private final int totalHours;
    private final int minCustomersPerCity;
    private final int maxCustomersPerCity;

    // NEW: limit trips per hour so policies have an effect
    private final int maxTripsPerHour;

    public SimulationConfig(int totalHours,
                            int minCustomersPerCity,
                            int maxCustomersPerCity,
                            int maxTripsPerHour) {

        this.totalHours = totalHours;
        this.minCustomersPerCity = minCustomersPerCity;
        this.maxCustomersPerCity = maxCustomersPerCity;
        this.maxTripsPerHour = maxTripsPerHour;
    }

    public int getTotalHours() {
        return totalHours;
    }

    public int getMinCustomersPerCity() {   // FIXED name
        return minCustomersPerCity;
    }

    public int getMaxCustomersPerCity() {
        return maxCustomersPerCity;
    }

    public int getMaxTripsPerHour() {
        return maxTripsPerHour;
    }

    // Default configuration
    public static SimulationConfig defaultConfig() {
        return new SimulationConfig(
                24 * 30 * 6,   // 6 months simulation
                2,
                8,
                10             // max trips per hour (tune: 5, 10, 15)
        );
    }
}
