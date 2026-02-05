package gr.abc.sim.core;

import gr.abc.sim.model.*;

import java.util.ArrayList;
import java.util.List;

public class WorldState {

    private int currentHour;


    private DistanceMatrix distanceMatrix;

    private final List<City> cities = new ArrayList<>();
    private final List<Warehouse> warehouses = new ArrayList<>();
    private final List<Truck> trucks = new ArrayList<>();
    private final List<Customer> customers = new ArrayList<>();
    private final List<Order> pendingOrders = new ArrayList<>();

    public int getCurrentHour() {
        return currentHour;
    }

    public void setCurrentHour(int currentHour) {
        this.currentHour = currentHour;
    }

    public DistanceMatrix getDistanceMatrix() {
        return distanceMatrix;
    }

    public void setDistanceMatrix(DistanceMatrix distanceMatrix) {
        this.distanceMatrix = distanceMatrix;
    }

    public List<City> getCities() {
        return cities;
    }

    public List<Warehouse> getWarehouses() {
        return warehouses;
    }

    public List<Truck> getTrucks() {
        return trucks;
    }

    public List<Customer> getCustomers() {
        return customers;
    }

    public List<Order> getPendingOrders() {
        return pendingOrders;
    }
}
