package simulation.infra;

public interface Cache {
    Object get(String key);
    void put(String key, Object value);
    CacheStats getStats();
}
