package gr.abc.sim.model;

public class Customer {

    public enum CustomerType {
        PRODUCER,
        CONSUMER
    }

    public enum StorageType {
        SHORT,
        LONG
    }

    private String id;
    private City city;
    private CustomerType customerType;
    private StorageType storageType;

    public Customer(String id, City city,
                    CustomerType customerType,
                    StorageType storageType) {

        this.id = id;
        this.city = city;
        this.customerType = customerType;
        this.storageType = storageType;
    }

    public String getId() {
        return id;
    }

    public City getCity() {
        return city;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public StorageType getStorageType() {
        return storageType;
    }

    @Override
    public String toString() {
        return "Customer " + id +
                " | " + customerType +
                " | Storage: " + storageType +
                " | City: " + city;
    }
}
