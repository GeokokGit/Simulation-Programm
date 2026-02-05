package gr.abc.sim.model;

public class Warehouse {

    private final City location;
    private final int shortCapacity;
    private final int longCapacity;


    private int shortStock = 0;
    private int longStock = 0;

    public Warehouse(City location, int shortCapacity, int longCapacity) {
        this.location = location;
        this.shortCapacity = shortCapacity;
        this.longCapacity = longCapacity;
    }

    public City getLocation() {
        return location;
    }

    public int getShortCapacity() {
        return shortCapacity;
    }

    public int getLongCapacity() {
        return longCapacity;
    }

    public int getShortStock() {
        return shortStock;
    }

    public int getLongStock() {
        return longStock;
    }


    public boolean canStore(Customer.StorageType storageType, int units) {
        if (units <= 0) return false;

        if (storageType == Customer.StorageType.SHORT) {
            return shortStock + units <= shortCapacity;
        } else {
            return longStock + units <= longCapacity;
        }
    }

    public void store(Customer.StorageType storageType, int units) {
        if (!canStore(storageType, units)) {
            throw new IllegalStateException("Not enough capacity to store " + units + " units (" + storageType + ")");
        }
        if (storageType == Customer.StorageType.SHORT) {
            shortStock += units;
        } else {
            longStock += units;
        }
    }


    public boolean canRelease(Customer.StorageType storageType, int units) {
        if (units <= 0) return false;

        if (storageType == Customer.StorageType.SHORT) {
            return shortStock >= units;
        } else {
            return longStock >= units;
        }
    }

    public void release(Customer.StorageType storageType, int units) {
        if (!canRelease(storageType, units)) {
            throw new IllegalStateException("Not enough stock to release " + units + " units (" + storageType + ")");
        }
        if (storageType == Customer.StorageType.SHORT) {
            shortStock -= units;
        } else {
            longStock -= units;
        }
    }

    @Override
    public String toString() {
        return "Warehouse in " + location
                + " | ShortCap=" + shortCapacity + " ShortStock=" + shortStock
                + " | LongCap=" + longCapacity + " LongStock=" + longStock;
    }
}



