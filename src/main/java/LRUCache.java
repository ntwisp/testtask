import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.locks.ReentrantLock;

public class LRUCache<K, V> {
    private final int capacity;
    private final ConcurrentHashMap<K, Node<K, V>> map;
    private final ReentrantLock lock = new ReentrantLock();

    private Node<K, V> head;
    private Node<K, V> tail;

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Емкость должна быть > 0");
        }
        this.capacity = capacity;
        this.map = new ConcurrentHashMap<>(capacity);
    }

    public V get(K key) {
        Node<K, V> node = map.get(key);
        if (node == null) {
            return null;
        }
        moveToHead(node);
        return node.value;
    }

    public void put(K key, V value) {
        Node<K, V> node = map.get(key);

        if (node != null) {
            node.value = value;
            moveToHead(node);
        } else {
            lock.lock();
            try {
                if (map.size() >= capacity) {
                    map.remove(tail.key);
                    removeNode(tail);
                }
                Node<K, V> newNode = new Node<>(key, value);
                addNodeToHead(newNode);
                map.put(key, newNode);
            } finally {
                lock.unlock();
            }
        }
    }

    private void moveToHead(Node<K, V> node) {
        lock.lock();
        try {
            removeNode(node);
            addNodeToHead(node);
        } finally {
            lock.unlock();
        }
    }

    private void addNodeToHead(Node<K, V> node) {
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
            node.prev = null;
        }
    }

    private void removeNode(Node<K, V> node) {
        if (node == head) {
            head = node.next;
        }
        if (node == tail) {
            tail = node.prev;
        }
        if (node.prev != null) {
            node.prev.next = node.next;
        }
        if (node.next != null) {
            node.next.prev = node.prev;
        }
        node.prev = node.next = null;
    }

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> prev, next;

        Node(K k, V v) {
            key = k;
            value = v;
        }
    }
}