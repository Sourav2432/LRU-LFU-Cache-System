package cache;

public class Node {
    int key;
    int value;
    int frequency;
    Node prev;
    Node next;

    public Node(int key, int value){
        this.key = key;
        this.value = value;
        this.frequency = 1;
    }

}
