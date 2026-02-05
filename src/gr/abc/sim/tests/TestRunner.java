package gr.abc.sim.tests;

public class TestRunner {

    public static void main(String[] args) {

        System.out.println("Running assert tests... (make sure -ea is enabled)\n");

        WarehouseAssertTest.run();
        RoadGraphAssertTest.run();
        PolicyAssertTest.run();

        System.out.println("All assert tests PASSED ✅");
    }
}

