package gr.abc.sim.model;

public class Truck {

    private String id;
    private int capacity;
    private int availableHour;

    public Truck(String id, int capacity) {
        this.id = id;
        this.capacity = capacity;
        this.availableHour = 0;
    }

    public boolean isAvailable(int currentHour) {
        return currentHour >= availableHour;
    }

    public void assignTrip(int finishHour) {
        this.availableHour = finishHour;
    }

    public String getId() {
        return id;
    }

    public int getCapacity() {
        return capacity;
    }

    @Override
    public String toString() {
        return "Truck " + id + " | Capacity: " + capacity;
    }
}
