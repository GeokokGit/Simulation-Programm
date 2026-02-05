package gr.abc.sim.metrics;

import gr.abc.sim.model.Trip;

public class MetricsCollector {

    private int totalTrips = 0;
    private int totalDistanceKm = 0;
    private int totalUnits = 0;

    private double totalRevenue = 0;
    private double totalCost = 0;

    public void recordTrip(Trip trip) {

        totalTrips++;

        totalDistanceKm += trip.getDistanceKm();
        totalUnits += trip.getOrder().getUnits();

        totalRevenue += trip.calculateRevenue();
        totalCost += trip.calculateTransportCost();
    }

    public double getProfit() {
        return totalRevenue - totalCost;
    }

    public String summaryLine() {
        return "Trips=" + totalTrips +
                " | Units=" + totalUnits +
                " | Distance=" + totalDistanceKm +
                " km | Revenue=" + String.format("%.2f", totalRevenue) +
                " | Cost=" + String.format("%.2f", totalCost) +
                " | Profit=" + String.format("%.2f", getProfit());
    }
    public int getTotalTrips() { return totalTrips; }
    public int getTotalUnits() { return totalUnits; }
    public int getTotalDistanceKm() { return totalDistanceKm; }
    public double getTotalRevenue() { return totalRevenue; }
    public double getTotalCost() { return totalCost; }


}