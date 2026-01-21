import cache.LRUCache;
import cache.LFUCache;

public class Main{
    public static void main(String[] args) {

        System.out.println("LRU Cache Operation Test");
        LRUCache lru = new LRUCache(2);
        lru.put(1,10);
        lru.put(2,20);
        System.out.println(lru.get(1));
        lru.put(3,30);
        System.out.println(lru.get(2));
        System.out.println(lru.get(3));

        System.out.println("\nLFU Cache Operation Test");
        LFUCache lfu = new LFUCache(2);         
        lfu.put(1,10);
        lfu.put(2,20);
        System.out.println(lfu.get(1));
        lfu.put(3,30);
        System.out.println(lfu.get(2));
        System.out.println(lfu.get(3));

    }

}
