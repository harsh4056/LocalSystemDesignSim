package simulation.core;

import simulation.infra.MessageQueue;
import java.util.HashMap;
import java.util.Map;

public class LoadBalancer {
    private Map<String, Worker> workers;
    private Map<String, MessageQueue<Task>> queues;
    private Map<String, Integer> routingStats;

    public LoadBalancer(Map<String, Worker> workers, Map<String, MessageQueue<Task>> queues) {
        this.workers = workers;
        this.queues = queues;
        this.routingStats = new HashMap<>();
    }

    private int pointer = 0;

    public boolean routeTask(Task task) {
        String[] ids = queues.keySet().toArray(new String[0]);
        String workerId = ids[pointer];
        pointer = (pointer + 1) % ids.length;  // move to next worker

        MessageQueue<Task> q = queues.get(workerId);
        boolean ok = q.publish(task);
        if (ok) {
            routingStats.put(workerId, routingStats.getOrDefault(workerId, 0) + 1);
            return true;
        }
        return false;
    }


    public Map<String, Integer> getRoutingStats() {
        return routingStats;
    }
}
