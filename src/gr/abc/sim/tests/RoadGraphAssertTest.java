package gr.abc.sim.tests;

import gr.abc.sim.core.RoadGraph;
import gr.abc.sim.model.City;

public class RoadGraphAssertTest {

    public static void run() {

        City a = new City("A");
        City b = new City("B");
        City c = new City("C");

        RoadGraph g = new RoadGraph();
        g.addBidirectionalRoad(a, b, 10);
        g.addBidirectionalRoad(b, c, 20);

        int distAC = g.shortestDistanceKm(a, c);
        assert distAC == 30 : "Expected A->C distance 30, got " + distAC;

        int distAA = g.shortestDistanceKm(a, a);
        assert distAA == 0 : "Expected A->A distance 0";
    }
}
