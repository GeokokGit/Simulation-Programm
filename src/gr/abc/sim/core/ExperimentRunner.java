package gr.abc.sim.core;

import gr.abc.sim.metrics.MetricsCollector;
import gr.abc.sim.policy.SchedulerPolicy;

public class ExperimentRunner {

    public static SimulationResult runOne(SimulationConfig config, long seed, SchedulerPolicy policy) {

        WorldState world = WorldBuilder.buildWorld(config, seed);
        DistanceMatrix dm = world.getDistanceMatrix();

        OrderGenerator generator = new OrderGenerator(seed);
        generator.precompute(world, config);

        MetricsCollector metrics = new MetricsCollector();

        SimulationEngine engine = new SimulationEngine(config, world, policy, metrics, dm, generator);
        engine.run();

        return new SimulationResult(
                seed,
                policy.getName(),
                metrics.getTotalTrips(),
                metrics.getTotalUnits(),
                metrics.getTotalDistanceKm(),
                metrics.getTotalRevenue(),
                metrics.getTotalCost(),
                metrics.getProfit()
        );
    }
}
