package gr.abc.sim.app;

import gr.abc.sim.core.*;
import gr.abc.sim.policy.FifoPolicy;
import gr.abc.sim.policy.NearestDistanceFirstPolicy;
import gr.abc.sim.policy.SchedulerPolicy;

public class Main {

    public static void main(String[] args) {

        System.out.println("ABC Logistics Simulation Started\n");

        SimulationConfig config = SimulationConfig.defaultConfig();

        long[] seeds = {111L, 222L, 333L};

        SchedulerPolicy[] policies = {
                new FifoPolicy(),
                new NearestDistanceFirstPolicy()
        };

        // Header (table)
        System.out.printf("%-6s | %-16s | %-6s | %-7s | %-10s | %-12s | %-10s | %-12s%n",
                "Seed", "Policy", "Trips", "Units", "DistanceKm", "Revenue", "Cost", "Profit");
        System.out.println("-----------------------------------------------------------------------------------------------");

        for (long seed : seeds) {
            for (SchedulerPolicy policy : policies) {

                SimulationResult r = ExperimentRunner.runOne(config, seed, policy);

                System.out.printf("%-6d | %-16s | %-6d | %-7d | %-10d | %-12.2f | %-10.2f | %-12.2f%n",
                        r.seed, r.policyName, r.trips, r.units, r.distanceKm, r.revenue, r.cost, r.profit);
            }
            System.out.println("-----------------------------------------------------------------------------------------------");
        }
    }
}



