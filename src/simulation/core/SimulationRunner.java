package simulation.core;

import simulation.infra.Cache;
import simulation.infra.LRUCache;
import simulation.infra.MessageQueue;
import simulation.storage.DBShard;
import simulation.storage.ShardedDB;

import java.util.*;

public class SimulationRunner {
    private LoadBalancer loadBalancer;
    private List<Worker> workers;
    private List<Thread> workerThreads;
    private Cache cache;
    private ShardedDB db;

    public SimulationRunner() {
        this.workers = new ArrayList<>();
        this.workerThreads = new ArrayList<>();
    }

    public void start(int numWorkers, int numShards, int cacheCapacity) {
        cache = new LRUCache(cacheCapacity);
        List<DBShard> shardList = new ArrayList<>();
        for (int i = 0; i < numShards; i++) {
            shardList.add(new DBShard("shard-" + i));
        }
        db = new ShardedDB(shardList);

        Map<String, Worker> workerMap = new HashMap<>();
        Map<String, MessageQueue<Task>> queueMap = new HashMap<>();

        for (int i = 0; i < numWorkers; i++) {
            String wid = "srv-" + i;
            MessageQueue<Task> q = new MessageQueue<>(100);
            Worker w = new Worker(wid, q, cache, db);
            workerMap.put(wid, w);
            queueMap.put(wid, q);

            Thread t = new Thread(w);
            workers.add(w);
            workerThreads.add(t);
            t.start();
        }
        loadBalancer = new LoadBalancer(workerMap, queueMap);
    }

    public void produceTasks(int numTasks) {
        String[] ops = {"add", "mul", "pow"};
        Random rand = new Random();

        for (int i = 0; i < numTasks; i++) {
            String op = ops[rand.nextInt(ops.length)];
            int a = rand.nextInt(10) + 1;  // keep numbers small for readability
            int b = rand.nextInt(10) + 1;
            Task t = new Task(i, "user-" + (i % 10), op, a, b, true);
            loadBalancer.routeTask(t);
        }
    }


    public void stop() {
        for (Worker w : workers) {
            w.stopWorker();
        }
    }

    public void printMetrics() {
        for (Worker w : workers) {
            System.out.println("Worker stats: processed=" + w.getProcessedCount() +
                    " failed=" + w.getFailedCount());
        }
        System.out.println("Routing stats: " + loadBalancer.getRoutingStats());
    }
}
