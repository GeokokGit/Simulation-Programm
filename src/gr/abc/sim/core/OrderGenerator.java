package gr.abc.sim.core;

import gr.abc.sim.model.Customer;
import gr.abc.sim.model.Order;
import gr.abc.sim.model.Warehouse;

import java.util.*;

public class OrderGenerator {

    private final Random rnd;
    private final Map<Integer, List<Order>> ordersByHour = new HashMap<>();
    private int nextOrderId = 1;

    public OrderGenerator(long seed) {
        this.rnd = new Random(seed);
    }


    public void precompute(WorldState world, SimulationConfig config) {

        int totalHours = config.getTotalHours();
        int hoursPerWeek = 24 * 7;
        int weeks = Math.max(1, totalHours / hoursPerWeek);

        List<Warehouse> warehouses = world.getWarehouses();

        for (Customer customer : world.getCustomers()) {


            Warehouse warehouse = pickWarehouseForCustomer(customer, warehouses, world);

            for (int w = 0; w < weeks; w++) {
                int base = w * hoursPerWeek;


                int h1 = base + rnd.nextInt(hoursPerWeek);
                int h2 = base + rnd.nextInt(hoursPerWeek);


                while (h2 == h1) {
                    h2 = base + rnd.nextInt(hoursPerWeek);
                }

                createOrderAtHour(customer, warehouse, h1);
                createOrderAtHour(customer, warehouse, h2);
            }
        }
    }


    public List<Order> getOrdersForHour(int hour) {
        return ordersByHour.getOrDefault(hour, Collections.emptyList());
    }



    private void createOrderAtHour(Customer customer, Warehouse warehouse, int hour) {


        int units = 1 + rnd.nextInt(50); // 1..50

        Order.OrderType type = (customer.getCustomerType() == Customer.CustomerType.PRODUCER)
                ? Order.OrderType.COLLECTION
                : Order.OrderType.DELIVERY;

        String id = "O" + (nextOrderId++);

        Order order = new Order(id, type, customer, warehouse, units, hour);

        ordersByHour.computeIfAbsent(hour, k -> new ArrayList<>()).add(order);
    }

    private Warehouse pickWarehouseForCustomer(Customer customer,
                                               List<Warehouse> warehouses,
                                               WorldState world) {

        Warehouse best = warehouses.get(0);
        int bestDist = world.getDistanceMatrix().getDistance(customer.getCity(), best.getLocation());

        for (Warehouse w : warehouses) {
            int d = world.getDistanceMatrix().getDistance(customer.getCity(), w.getLocation());
            if (d < bestDist) {
                bestDist = d;
                best = w;
            }
        }
        return best;
    }
}
