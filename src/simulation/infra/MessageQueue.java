package simulation.infra;

import java.util.LinkedList;
import java.util.Queue;

public class MessageQueue<T> {
    private Queue<T> mainQueue;
    private Queue<T> deadLetterQueue;
    private int capacity;

    public MessageQueue(int capacity) {
        this.capacity = capacity;
        this.mainQueue = new LinkedList<>();
        this.deadLetterQueue = new LinkedList<>();
    }

    public synchronized boolean publish(T task) {
        if (mainQueue.size() < capacity) {
            return mainQueue.offer(task);
        } else {
            // overflow → send to DLQ
            deadLetterQueue.offer(task);
            return false;
        }
    }

    public synchronized T consume() {
        return mainQueue.poll();
    }

    public synchronized void ack() {
        // in real MQ you'd acknowledge processed messages
        // here we do nothing
    }

    public synchronized int getQueueSize() {
        return mainQueue.size();
    }

    public synchronized int getDeadLetterSize() {
        return deadLetterQueue.size();
    }
}
