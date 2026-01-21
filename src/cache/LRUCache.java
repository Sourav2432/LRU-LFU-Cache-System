package cache;

import java.util.HashMap;

public class LRUCache {

    private int capacity;
    private HashMap<Integer, Node> map;
    private Node head;
    private Node tail;

    public LRUCache(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

// GET operataion
    public int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);
        remove(node);
        insertAtFront(node);
        return node.value;
    }

// PUT operation
    public void put(int key, int value){
        if(map.containsKey(key)){
            Node node = map.get(key); 
            node.value = value;
            remove(node);
            insertAtFront(node);
        } else {
            if(map.size() == capacity){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }

            Node newNode = new Node(key, value);
            insertAtFront(newNode);
            map.put(key,newNode);
        }
    }

// Helper methods
    private void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

   private void insertAtFront(Node node){
        node.next = head.next;
        node.prev = head;
        head.next.prev = node;
        head.next = node;
   } 
}



