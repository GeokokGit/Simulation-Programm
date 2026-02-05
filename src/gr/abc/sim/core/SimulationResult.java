package gr.abc.sim.core;

public class SimulationResult {

    public final long seed;
    public final String policyName;

    public final int trips;
    public final int units;
    public final int distanceKm;

    public final double revenue;
    public final double cost;
    public final double profit;

    public SimulationResult(long seed, String policyName,
                            int trips, int units, int distanceKm,
                            double revenue, double cost, double profit) {
        this.seed = seed;
        this.policyName = policyName;
        this.trips = trips;
        this.units = units;
        this.distanceKm = distanceKm;
        this.revenue = revenue;
        this.cost = cost;
        this.profit = profit;
    }
}
