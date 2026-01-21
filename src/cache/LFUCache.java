package cache;

import java.util.HashMap;

public class LFUCache {
    private int capacity;
    private int minFrequency;
    private HashMap<Integer, Node> nodeMap;
    private HashMap<Integer, DoublyList> freqMap;

    public LFUCache(int capacity){
        this.capacity = capacity;
        this.minFrequency = 0;
        nodeMap = new HashMap<>();
        freqMap = new HashMap<>();
    }

    public int get(int key){
        if(!nodeMap.containsKey(key)){
            return -1;
        }

        Node node = nodeMap.get(key);
        updateFreq(node);
        return node.value;
    }

    public void put(int key, int value){
        if(capacity == 0)return ;
        if(nodeMap.containsKey(key)){
            Node node = nodeMap.get(key);
            node.value =  value;
            updateFreq(node);
        } else {
            if(nodeMap.size()==capacity) {
                DoublyList minList = freqMap.get(minFrequency);
                Node removed = minList.removeLast();
                nodeMap.remove(removed.key);
            }

            Node newNode = new Node(key, value);
            minFrequency = 1;
            DoublyList list = freqMap.getOrDefault(1, new DoublyList());
            list.add(newNode);
            freqMap.put(1,list);
            nodeMap.put(key,newNode);
        }
    }

    private void updateFreq(Node node){
        int freq = node.frequency;
        DoublyList list = freqMap.get(freq);
        list.remove(node);

        if(freq == minFrequency && list.size==0){
            minFrequency++;
        }

        node.frequency++;
        DoublyList nextList = freqMap.getOrDefault(node.frequency, new DoublyList());
        nextList.add(node);
        freqMap.put(node.frequency, nextList);
    }

    class DoublyList {
        Node head, tail;
        int size;

        DoublyList() {
            head = new Node(0, 0);
            tail = new Node(0, 0);
            head.next = tail;
            tail.prev = head;
            size = 0;
        }

        void add(Node node) {
            node.next = head.next;
            node.prev = head;
            node.next.prev = node;
            head.next = node;
            size++;
        }

        void remove(Node node) {
            node.prev.next = node.next;
            node.next.prev = node.prev;
            size--; 
        }

        Node removeLast() {
            if(size > 0) {
                Node last = tail.prev;
                remove(last);
                return last;
            }
            return null;
        }

    }


    
}
