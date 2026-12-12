package lru_cache;

import java.util.HashMap;

public class LRU {
    HashMap<Integer, Used> cache;
    int capacity;

    public LRU(int capacity) {
        this.capacity = capacity;
        this.cache = new HashMap<>();
    }

    public int get(int key)
    {
        if (cache.containsKey(key)) {
            cache.put(key, new Used(cache.get(key).key, cache.get(key).value + 1));
            return cache.get(key).key;
        }
        return -1;
    }

    public void put(int key, int value) {
        if (cache.size() >= capacity) {
            // Remove the least recently used item from the cache
            for(Integer k : cache.keySet()) {
                if (cache.get(k).value == 1) {
                    cache.remove(k);
                    break;
                }
            }
        }
        cache.put(key, new Used(value, 1));
    }
    
    public class Used {
        int key;
        int value;

        public Used(int key, int value) {
            this.key = key;
            this.value = value;
        }
    }
}

