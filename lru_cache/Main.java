package lru_cache;

public class Main {
    public static void main(String[] args){
        LRU lru = new LRU(2);
        lru.put(1, 1);
        lru.put(2, 2);
        System.out.println(lru.get(1));       // returns 1
        lru.put(3, 3);    // evicts key 2
        System.out.println(lru.get(2));       // returns -1 (not found)
    }
}
