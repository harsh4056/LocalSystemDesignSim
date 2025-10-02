package simulation;

import simulation.core.SimulationRunner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        SimulationRunner sim = new SimulationRunner();
        sim.start(5, 3, 50);   // 5 workers, 3 shards, cache capacity 50
        sim.produceTasks(100); // push 100 tasks
        Thread.sleep(100);
        sim.stop();
        sim.printMetrics();
    }
}
