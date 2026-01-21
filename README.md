# LRU & LFU Cache Implementation

This project provides efficient implementations of **Least Recently Used (LRU)** and **Least Frequently Used (LFU)** cache data structures in Java.

## Project Structure

```
src/
├── Main.java              # Test and demonstration file
└── cache/
    ├── LRUCache.java      # Least Recently Used Cache implementation
    ├── LFUCache.java      # Least Frequently Used Cache implementation
    └── Node.java          # Node class used by both cache implementations
```

## Overview

### LRU Cache (Least Recently Used)

**LRUCache** is a fixed-size cache that evicts the least recently used item when the cache reaches capacity.

- **Time Complexity**: O(1) for both `get()` and `put()` operations
- **Space Complexity**: O(capacity)
- **Data Structure**: HashMap + Doubly Linked List
- **Use Cases**: Recently accessed items are more likely to be accessed again (temporal locality)

**Key Methods:**
- `get(int key)`: Returns the value for a given key, marks the item as recently used
- `put(int key, int value)`: Inserts or updates a key-value pair, marks as most recently used

**How it works:**
- Most recently used items are at the front (after head)
- Least recently used items are at the back (before tail)
- When capacity is exceeded, the item at the tail (least recently used) is removed
- Any access to an item moves it to the front

### LFU Cache (Least Frequently Used)

**LFUCache** is a fixed-size cache that evicts the least frequently used item when the cache reaches capacity.

- **Time Complexity**: O(1) for both `get()` and `put()` operations
- **Space Complexity**: O(capacity)
- **Data Structure**: HashMap + HashMap of DoublyLinked Lists
- **Use Cases**: Frequently accessed items are more likely to be accessed again (frequency-based eviction)

**Key Methods:**
- `get(int key)`: Returns the value for a given key, increments access frequency
- `put(int key, int value)`: Inserts or updates a key-value pair with frequency tracking

**How it works:**
- Tracks the frequency (number of accesses) for each item
- Items are organized by frequency in separate doubly linked lists
- When capacity is exceeded, the least frequently used item is removed
- If multiple items have the same minimum frequency, the least recently used among them is removed
- Each access increments an item's frequency and moves it to the next frequency list

## Node Class

The `Node` class represents a cache entry:

```java
class Node {
    int key;              // Cache key
    int value;            // Cache value
    int frequency;        // Access frequency (used by LFU)
    Node prev;            // Previous node in linked list
    Node next;            // Next node in linked list
}
```

## Usage Example

```java
// LRU Cache with capacity 2
LRUCache lru = new LRUCache(2);
lru.put(1, 10);
lru.put(2, 20);
System.out.println(lru.get(1));  // Output: 10 (marks key 1 as recently used)
lru.put(3, 30);                   // Key 2 is evicted (least recently used)
System.out.println(lru.get(2));  // Output: -1 (key 2 was evicted)
System.out.println(lru.get(3));  // Output: 30

// LFU Cache with capacity 2
LFUCache lfu = new LFUCache(2);
lfu.put(1, 10);
lfu.put(2, 20);
System.out.println(lfu.get(1));  // Output: 10 (frequency of key 1 becomes 2)
lfu.put(3, 30);                   // Key 2 is evicted (least frequently used)
System.out.println(lfu.get(2));  // Output: -1 (key 2 was evicted)
System.out.println(lfu.get(3));  // Output: 30
```

## Comparison: LRU vs LFU

| Feature | LRU | LFU |
|---------|-----|-----|
| Eviction Policy | Least Recently Used | Least Frequently Used |
| Time Complexity | O(1) | O(1) |
| Space Complexity | O(capacity) | O(capacity) |
| Best For | Temporal locality | Frequency-based access patterns |
| Implementation | Doubly Linked List | HashMap of Doubly Linked Lists |

## Running the Code

Compile and run the project:

```bash
cd src
javac cache/Node.java cache/LRUCache.java cache/LFUCache.java Main.java
java Main
```

Expected Output:
```
LRU Cache Operation Test
10
-1
30

LFU Cache Operation Test
10
-1
30
```

## Implementation Details

### LRU Cache
- Uses a **HashMap** for O(1) key lookups
- Uses a **Doubly Linked List** to maintain insertion/access order
- Head pointer points to most recently used items
- Tail pointer points to least recently used items

### LFU Cache
- Uses a **HashMap** (`nodeMap`) for O(1) key lookups
- Uses another **HashMap** (`freqMap`) that maps frequency → DoublyLinkedList of nodes at that frequency
- Maintains a `minFrequency` variable to quickly find the least frequently used item
- Implements an inner `DoublyList` class for managing nodes at each frequency level

## Complexity Analysis

### LRU Cache
- **get(key)**: O(1) - HashMap lookup + remove/insert in linked list
- **put(key, value)**: O(1) - HashMap operation + linked list manipulation
- **Space**: O(capacity) - HashMap stores up to capacity items

### LFU Cache
- **get(key)**: O(1) - HashMap lookups + DoublyList operations
- **put(key, value)**: O(1) - HashMap operations + DoublyList operations
- **Space**: O(capacity) - HashMap and frequency maps store up to capacity items

## Algorithm Concepts

### Doubly Linked List Operations
Both implementations use doubly linked lists for O(1) insertion and deletion:
- `add(node)`: Insert at front of list (O(1))
- `remove(node)`: Remove from middle of list (O(1))
- `removeLast()`: Remove from end of list (O(1))

### Frequency Management (LFU)
The LFU cache maintains frequency lists using a HashMap:
- Each frequency has an associated DoublyLinkedList
- `minFrequency` tracks the lowest frequency with at least one item
- When evicting, removes the last item from the minFrequency list
- When accessing, moves item from frequency f to frequency f+1

## Author Notes

This implementation demonstrates key DSA concepts:
- Hash tables for fast lookups
- Linked lists for efficient insertion/deletion
- Maintaining invariants (min frequency) for optimization
- Cache eviction policies

Both implementations provide O(1) amortized time complexity for all operations, making them suitable for high-performance applications requiring fast cache access.
