package gr.abc.sim.core;

import gr.abc.sim.model.*;

import java.util.*;

public class WorldBuilder {

    public static WorldState buildWorld(SimulationConfig config, long seed) {

        Random rnd = new Random(seed);


        String[] cityNames = {
                "Ioanina","Kastoria","Thessaloniki","Kavala","Larisa",
                "Kozani","Veria","Serres","Xanthi","Volos",
                "Florina","Kilkis","Drama","Alexandroupoli","Thiba",
                "Athens","Agrinio","Halkida","Lamia","Trikala"
        };

        City[] cities = new City[cityNames.length];
        Map<String, City> cityByName = new HashMap<>();

        for (int i = 0; i < cityNames.length; i++) {
            City c = new City(cityNames[i]);
            cities[i] = c;
            cityByName.put(c.getName(), c);
        }


        City athens = findCity(cities, "Athens");
        City thess = findCity(cities, "Thessaloniki");
        City larisa = findCity(cities, "Larisa");
        City volos = findCity(cities, "Volos");
        City kozani = findCity(cities, "Kozani");


        Warehouse[] warehouses = {
                new Warehouse(thess, 1000, 8000),
                new Warehouse(athens, 2000, 15000),
                new Warehouse(larisa, 500, 5000),
                new Warehouse(volos, 1000, 3000),
                new Warehouse(kozani, 2000, 8000)
        };


        Truck[] trucks = new Truck[25 + 20 + 10];
        int idx = 0;

        for (int i = 1; i <= 25; i++) trucks[idx++] = new Truck("S" + i, 10);
        for (int i = 1; i <= 20; i++) trucks[idx++] = new Truck("M" + i, 23);
        for (int i = 1; i <= 10; i++) trucks[idx++] = new Truck("L" + i, 45);


        List<Customer> customers = new ArrayList<>();

        for (City c : cities) {
            int count = rnd.nextInt(config.getMaxCustomersPerCity() - config.getMinCustomersPerCity() + 1)
                    + config.getMinCustomersPerCity();

            for (int i = 1; i <= count; i++) {
                Customer.CustomerType ct = rnd.nextBoolean()
                        ? Customer.CustomerType.PRODUCER
                        : Customer.CustomerType.CONSUMER;

                Customer.StorageType st = rnd.nextBoolean()
                        ? Customer.StorageType.SHORT
                        : Customer.StorageType.LONG;

                customers.add(new Customer(c.getName() + "-C" + i, c, ct, st));
            }
        }


        RoadGraph graph = RoadNetworkFactory.buildRoadGraph(cityByName);

        DistanceMatrix dm = new DistanceMatrix();
        for (int i = 0; i < cities.length; i++) {
            for (int j = i + 1; j < cities.length; j++) {
                int km = graph.shortestDistanceKm(cities[i], cities[j]);
                dm.putDistance(cities[i], cities[j], km);
            }
        }


        WorldState world = new WorldState();
        world.setDistanceMatrix(dm);

        for (City c : cities) world.getCities().add(c);
        for (Warehouse w : warehouses) world.getWarehouses().add(w);
        for (Truck t : trucks) world.getTrucks().add(t);
        for (Customer cust : customers) world.getCustomers().add(cust);

        return world;
    }

    private static City findCity(City[] cities, String name) {
        for (City c : cities) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        throw new IllegalArgumentException("City not found: " + name);
    }
}
