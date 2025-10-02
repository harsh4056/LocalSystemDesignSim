package simulation.infra;

import java.util.LinkedHashMap;
import java.util.Map;

public class LRUCache implements Cache {
    private final int capacity;
    private final Map<String, Object> store;
    private int hit = 0;
    private int miss = 0;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.store = new LinkedHashMap<String, Object>(capacity, 0.75f, true) {
            @Override
            protected boolean removeEldestEntry(Map.Entry<String, Object> eldest) {
                return size() > LRUCache.this.capacity;
            }
        };
    }

    @Override
    public synchronized Object get(String key) {
        if (store.containsKey(key)) {
            hit++;
            return store.get(key);
        }
        miss++;
        return null;
    }

    @Override
    public synchronized void put(String key, Object value) {
        store.put(key, value);
    }

    @Override
    public synchronized CacheStats getStats() {
        return new CacheStats(hit, miss, store.size());
    }
}
