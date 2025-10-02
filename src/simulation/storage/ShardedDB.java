package simulation.storage;

import java.util.*;

public class ShardedDB {
    private List<DBShard> shards;
    private ConsistentHashRing ring;

    public ShardedDB(List<DBShard> shards) {
        this.shards = shards;
        List<String> ids = new ArrayList<>();
        for (DBShard s : shards) {
            ids.add(s.getShardId());
        }
        this.ring = new ConsistentHashRing(ids, 100);
    }

    private DBShard getShardForKey(String key) {
        String shardId = ring.getNode(key);
        for (DBShard s : shards) {
            if (s.getShardId().equals(shardId)) {
                return s;
            }
        }
        throw new RuntimeException("Shard not found: " + shardId);
    }

    public Object read(String key) {
        DBShard s = getShardForKey(key);
        return s.read(key);
    }

    public void write(String key, Object value) {
        DBShard s = getShardForKey(key);
        s.write(key, value);
    }

    public Map<String, Integer> getStats() {
        Map<String, Integer> stats = new HashMap<>();
        for (DBShard s : shards) {
            stats.put(s.getShardId(), s.getSize());
        }
        return stats;
    }
}
