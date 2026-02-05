package gr.abc.sim.core;

import gr.abc.sim.model.City;

import java.util.Map;

public class RoadNetworkFactory {

    public static RoadGraph buildRoadGraph(Map<String, City> cityByName) {

        RoadGraph g = new RoadGraph();

        // Short helper
        City ath = cityByName.get("Athens");
        City thi = cityByName.get("Thiba");
        City hal = cityByName.get("Halkida");
        City lam = cityByName.get("Lamia");
        City tri = cityByName.get("Trikala");
        City lar = cityByName.get("Larisa");
        City vol = cityByName.get("Volos");
        City thess = cityByName.get("Thessaloniki");

        City ver = cityByName.get("Veria");
        City koz = cityByName.get("Kozani");
        City flo = cityByName.get("Florina");
        City kas = cityByName.get("Kastoria");
        City ioa = cityByName.get("Ioanina");
        City agr = cityByName.get("Agrinio");

        City kil = cityByName.get("Kilkis");
        City ser = cityByName.get("Serres");
        City dra = cityByName.get("Drama");
        City kav = cityByName.get("Kavala");
        City xan = cityByName.get("Xanthi");
        City ale = cityByName.get("Alexandroupoli");

        // Central / South backbone
        g.addBidirectionalRoad(ath, thi, 90);
        g.addBidirectionalRoad(ath, hal, 80);
        g.addBidirectionalRoad(thi, lam, 140);
        g.addBidirectionalRoad(lam, tri, 110);
        g.addBidirectionalRoad(tri, lar, 70);
        g.addBidirectionalRoad(lar, vol, 60);
        g.addBidirectionalRoad(lar, thess, 150);

        // West / Macedonia
        g.addBidirectionalRoad(thess, ver, 70);
        g.addBidirectionalRoad(ver, koz, 80);
        g.addBidirectionalRoad(koz, flo, 70);
        g.addBidirectionalRoad(flo, kas, 60);
        g.addBidirectionalRoad(kas, ioa, 200);
        g.addBidirectionalRoad(ioa, tri, 100);
        g.addBidirectionalRoad(agr, ioa, 90);
        g.addBidirectionalRoad(agr, ath, 300);

        // East / Thrace
        g.addBidirectionalRoad(thess, kil, 55);
        g.addBidirectionalRoad(kil, ser, 35);
        g.addBidirectionalRoad(ser, dra, 40);
        g.addBidirectionalRoad(dra, kav, 45);
        g.addBidirectionalRoad(kav, xan, 55);
        g.addBidirectionalRoad(xan, ale, 120);

        // Extra shortcuts to reduce detours
        g.addBidirectionalRoad(thess, kav, 170);
        g.addBidirectionalRoad(koz, lar, 170);

        return g;
    }
}
