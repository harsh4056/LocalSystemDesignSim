package simulation.storage;

import java.util.HashMap;
import java.util.Map;

public class DBShard {
    private String shardId;
    private Map<String, Object> storage;

    public DBShard(String shardId) {
        this.shardId = shardId;
        this.storage = new HashMap<>();
    }

    public synchronized Object read(String key) {
        return storage.get(key);
    }

    public synchronized void write(String key, Object value) {
        storage.put(key, value);
    }

    public synchronized int getSize() {
        return storage.size();
    }

    public String getShardId() {
        return shardId;
    }
}
