package gr.abc.sim.tests;

import gr.abc.sim.model.City;
import gr.abc.sim.model.Customer;
import gr.abc.sim.model.Warehouse;

public class WarehouseAssertTest {

    public static void run() {

        City athens = new City("Athens");
        Warehouse w = new Warehouse(athens, 100, 200);


        assert w.getShortStock() == 0 : "Short stock should start at 0";
        assert w.getLongStock() == 0 : "Long stock should start at 0";


        assert w.canStore(Customer.StorageType.SHORT, 50) : "Should store 50 short";
        w.store(Customer.StorageType.SHORT, 50);
        assert w.getShortStock() == 50 : "Short stock should be 50";


        assert !w.canStore(Customer.StorageType.SHORT, 60) : "Should NOT store 60 more short (would exceed 100)";

        w.store(Customer.StorageType.LONG, 100);
        assert w.getLongStock() == 100 : "Long stock should be 100";


        assert w.canRelease(Customer.StorageType.LONG, 30) : "Should release 30 long";
        w.release(Customer.StorageType.LONG, 30);
        assert w.getLongStock() == 70 : "Long stock should be 70 after release";


        assert !w.canRelease(Customer.StorageType.LONG, 999) : "Should NOT release more than stock";
    }
}

