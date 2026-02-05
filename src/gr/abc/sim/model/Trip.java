package gr.abc.sim.model;

public class Trip {

    private Order order;
    private Truck truck;

    private int distanceKm;
    private int startHour;
    private int finishHour;

    public Trip(Order order, Truck truck,
                int distanceKm,
                int startHour,
                int finishHour) {

        this.order = order;
        this.truck = truck;
        this.distanceKm = distanceKm;
        this.startHour = startHour;
        this.finishHour = finishHour;
    }

    public Order getOrder() {
        return order;
    }

    public Truck getTruck() {
        return truck;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    public int getStartHour() {
        return startHour;
    }

    public int getFinishHour() {
        return finishHour;
    }

    public double calculateTransportCost() {
        return (distanceKm / 100.0) * 10.0;
    }

    public double calculateRevenue() {
        return (order.getUnits() * distanceKm / 100.0) * 10.0;
    }

    @Override
    public String toString() {
        return "Trip | Order: " + order.getId() +
                " | Truck: " + truck.getId() +
                " | Distance: " + distanceKm +
                " km | Start: " + startHour +
                " | Finish: " + finishHour;
    }
}
