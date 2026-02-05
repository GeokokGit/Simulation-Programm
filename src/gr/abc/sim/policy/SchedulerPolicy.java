package gr.abc.sim.policy;

import gr.abc.sim.core.WorldState;
import gr.abc.sim.model.Order;
import gr.abc.sim.model.Truck;

import java.util.List;

public interface SchedulerPolicy {

    String getName();

    Order selectNextOrder(List<Order> pendingOrders,
                          List<Truck> availableTrucks,
                          WorldState world);
}
