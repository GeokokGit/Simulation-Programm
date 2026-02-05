package gr.abc.sim.policy;

import gr.abc.sim.core.WorldState;
import gr.abc.sim.model.City;
import gr.abc.sim.model.Order;
import gr.abc.sim.model.Truck;

import java.util.List;

public class NearestDistanceFirstPolicy implements SchedulerPolicy {

    @Override
    public String getName() {
        return "NEAREST_DISTANCE";
    }

    @Override
    public Order selectNextOrder(List<Order> pendingOrders,
                                 List<Truck> availableTrucks,
                                 WorldState world) {

        if (pendingOrders.isEmpty()) return null;

        Order best = null;
        int bestDist = Integer.MAX_VALUE;

        for (Order o : pendingOrders) {
            City origin;
            City destination;

            if (o.getType() == Order.OrderType.COLLECTION) {
                origin = o.getCustomer().getCity();
                destination = o.getWarehouse().getLocation();
            } else { // DELIVERY
                origin = o.getWarehouse().getLocation();
                destination = o.getCustomer().getCity();
            }

            int d = world.getDistanceMatrix().getDistance(origin, destination);
            if (d < bestDist) {
                bestDist = d;
                best = o;
            }
        }

        return best;
    }
}
