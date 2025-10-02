package simulation.core;

import simulation.infra.Cache;
import simulation.infra.MessageQueue;
import simulation.storage.ShardedDB;

public class Worker implements Runnable {
    private String workerId;
    private MessageQueue<Task> queue;
    private Cache cache;
    private ShardedDB db;
    private boolean healthy;

    private int processedCount;
    private int failedCount;
    private boolean running;

    public Worker(String workerId, MessageQueue<Task> queue, Cache cache, ShardedDB db) {
        this.workerId = workerId;
        this.queue = queue;
        this.cache = cache;
        this.db = db;
        this.healthy = true;
        this.running = true;
    }

    @Override
    public void run() {
        while (running) {
            try {
                Task task = queue.consume();
                if (task != null) {
                    int result = task.compute();
                    processedCount++;


                    simulation.infra.Logger.info("[" + workerId + "] Task#" + task.getTaskId() +
                            ": " + task.getOperation() +
                            " a=" + task.getA() + " b=" + task.getB() +
                            " → result=" + result);

                    // TODO: cache + DB write-through
                }
            } catch (Exception e) {
                failedCount++;
                simulation.infra.Logger.error("[" + workerId + "] Failed task", e);
            }
        }
    }



    public boolean isHealthy() { return healthy; }
    public void stopWorker() { this.running = false; }
    public int getProcessedCount() { return processedCount; }
    public int getFailedCount() { return failedCount; }
}
