package gr.abc.sim.tests;

import gr.abc.sim.core.DistanceMatrix;
import gr.abc.sim.core.WorldState;
import gr.abc.sim.model.*;
import gr.abc.sim.policy.NearestDistanceFirstPolicy;
import gr.abc.sim.policy.SchedulerPolicy;

import java.util.ArrayList;
import java.util.List;

public class PolicyAssertTest {

    public static void run() {

        City a = new City("A");
        City b = new City("B");
        City c = new City("C");

        Warehouse wB = new Warehouse(b, 1000, 1000);

        Customer custA = new Customer("A-C1", a, Customer.CustomerType.PRODUCER, Customer.StorageType.SHORT);
        Customer custC = new Customer("C-C1", c, Customer.CustomerType.PRODUCER, Customer.StorageType.SHORT);

        Order o1 = new Order("O1", Order.OrderType.COLLECTION, custA, wB, 10, 0); // A->B
        Order o2 = new Order("O2", Order.OrderType.COLLECTION, custC, wB, 10, 0); // C->B

        DistanceMatrix dm = new DistanceMatrix();
        dm.putDistance(a, b, 100); // A->B = 100
        dm.putDistance(c, b, 50);  // C->B = 50 (nearer)

        WorldState world = new WorldState();
        world.setDistanceMatrix(dm);

        List<Order> pending = new ArrayList<>();
        pending.add(o1);
        pending.add(o2);

        List<Truck> trucks = new ArrayList<>();
        trucks.add(new Truck("T1", 10));

        SchedulerPolicy policy = new NearestDistanceFirstPolicy();
        Order selected = policy.selectNextOrder(pending, trucks, world);

        assert selected != null : "Policy returned null";
        assert selected.getId().equals("O2") : "Expected O2 (nearer), got " + selected.getId();
    }
}

