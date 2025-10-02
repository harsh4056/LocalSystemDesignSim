package simulation.infra;

public class CacheStats {
    private int hit;
    private int miss;
    private int size;

    public CacheStats(int hit, int miss, int size) {
        this.hit = hit;
        this.miss = miss;
        this.size = size;
    }

    public int getHit() { return hit; }
    public int getMiss() { return miss; }
    public int getSize() { return size; }

    @Override
    public String toString() {
        return "CacheStats{hit=" + hit + ", miss=" + miss + ", size=" + size + "}";
    }
}
