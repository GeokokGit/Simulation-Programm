package gr.abc.sim.policy;

import gr.abc.sim.core.WorldState;
import gr.abc.sim.model.Order;
import gr.abc.sim.model.Truck;

import java.util.List;

public class FifoPolicy implements SchedulerPolicy {

    @Override
    public String getName() {
        return "FIFO";
    }

    @Override
    public Order selectNextOrder(List<Order> pendingOrders,
                                 List<Truck> availableTrucks,
                                 WorldState world) {

        if (pendingOrders.isEmpty()) {
            return null;
        }

        return pendingOrders.get(0);
    }
}
