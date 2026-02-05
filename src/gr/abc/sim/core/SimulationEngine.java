package gr.abc.sim.core;

import gr.abc.sim.metrics.MetricsCollector;
import gr.abc.sim.model.*;
import gr.abc.sim.policy.SchedulerPolicy;

import java.util.ArrayList;
import java.util.List;

public class SimulationEngine {

    private final SimulationConfig config;
    private final WorldState world;
    private final SchedulerPolicy policy;
    private final MetricsCollector metrics;
    private final DistanceMatrix distanceMatrix;
    private final OrderGenerator orderGenerator;

    public SimulationEngine(SimulationConfig config,
                            WorldState world,
                            SchedulerPolicy policy,
                            MetricsCollector metrics,
                            DistanceMatrix distanceMatrix,
                            OrderGenerator orderGenerator) {

        this.config = config;
        this.world = world;
        this.policy = policy;
        this.metrics = metrics;
        this.distanceMatrix = distanceMatrix;
        this.orderGenerator = orderGenerator;
    }

    public void run() {

        for (int hour = 0; hour < config.getTotalHours(); hour++) {

            world.setCurrentHour(hour);

            // 1) Add new orders scheduled for this hour
            List<Order> newOrders = orderGenerator.getOrdersForHour(hour);
            if (!newOrders.isEmpty()) {
                world.getPendingOrders().addAll(newOrders);
            }

            List<Order> pending = world.getPendingOrders();
            List<Truck> trucks = world.getTrucks();

            int tripsThisHour = 0;
            int maxTrips = config.getMaxTripsPerHour();

            for (Truck truck : trucks) {

                if (tripsThisHour >= maxTrips) break;
                if (!truck.isAvailable(hour)) continue;
                if (pending.isEmpty()) break;

                // NEW: only consider orders that are feasible right now (warehouse capacity/stock)
                List<Order> feasible = new ArrayList<>();
                for (Order o : pending) {
                    if (isFeasibleNow(o)) feasible.add(o);
                }

                if (feasible.isEmpty()) {
                    // Nothing can be executed now -> keep all pending and move to next hour
                    break;
                }

                Order selected = policy.selectNextOrder(feasible, trucks, world);
                if (selected == null) break;

                // execute the selected order (and update warehouse stock)
                executeOrder(selected, truck, hour);

                tripsThisHour++;
            }
        }


    }

    private boolean isFeasibleNow(Order o) {
        Warehouse w = o.getWarehouse();
        Customer c = o.getCustomer();
        int units = o.getUnits();
        Customer.StorageType st = c.getStorageType();

        if (o.getType() == Order.OrderType.COLLECTION) {
            // needs free capacity
            return w.canStore(st, units);
        } else {
            // DELIVERY needs available stock
            return w.canRelease(st, units);
        }
    }

    private void executeOrder(Order selected, Truck truck, int hour) {

        City origin;
        City destination;

        if (selected.getType() == Order.OrderType.COLLECTION) {
            origin = selected.getCustomer().getCity();
            destination = selected.getWarehouse().getLocation();
        } else { // DELIVERY
            origin = selected.getWarehouse().getLocation();
            destination = selected.getCustomer().getCity();
        }

        int distance = distanceMatrix.getDistance(origin, destination);

        int travelHours = distance / 100;
        if (travelHours == 0 && distance > 0) travelHours = 1;

        int finishHour = hour + travelHours;

        Trip trip = new Trip(selected, truck, distance, hour, finishHour);

        // IMPORTANT: update warehouse stock AFTER feasibility is guaranteed
        Warehouse w = selected.getWarehouse();
        Customer c = selected.getCustomer();
        Customer.StorageType st = c.getStorageType();

        if (selected.getType() == Order.OrderType.COLLECTION) {
            w.store(st, selected.getUnits());
        } else {
            w.release(st, selected.getUnits());
        }

        truck.assignTrip(finishHour);
        selected.markCompleted();

        metrics.recordTrip(trip);
        world.getPendingOrders().remove(selected);
    }
}

