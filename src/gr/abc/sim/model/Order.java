package gr.abc.sim.model;

public class Order {

    public enum OrderType {
        COLLECTION,   // Producer -> Warehouse
        DELIVERY      // Warehouse -> Consumer
    }

    public enum OrderStatus {
        PENDING,
        SCHEDULED,
        COMPLETED
    }

    private String id;
    private OrderType type;

    private Customer customer;
    private Warehouse warehouse;

    private int units;
    private int createdHour;

    private OrderStatus status;

    public Order(String id,
                 OrderType type,
                 Customer customer,
                 Warehouse warehouse,
                 int units,
                 int createdHour) {

        this.id = id;
        this.type = type;
        this.customer = customer;
        this.warehouse = warehouse;
        this.units = units;
        this.createdHour = createdHour;
        this.status = OrderStatus.PENDING;
    }

    public String getId() {
        return id;
    }

    public OrderType getType() {
        return type;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Warehouse getWarehouse() {
        return warehouse;
    }

    public int getUnits() {
        return units;
    }

    public int getCreatedHour() {
        return createdHour;
    }

    public OrderStatus getStatus() {
        return status;
    }

    public void markScheduled() {
        this.status = OrderStatus.SCHEDULED;
    }

    public void markCompleted() {
        this.status = OrderStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "Order " + id +
                " | " + type +
                " | Units: " + units +
                " | Customer: " + customer.getId() +
                " | Warehouse: " + warehouse.getLocation() +
                " | Status: " + status;
    }
}
