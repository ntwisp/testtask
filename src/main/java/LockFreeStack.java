import java.util.concurrent.atomic.AtomicReference;

public class LockFreeStack<T> {
    private static final class Node<T> {
        final T value;
        final Node<T> next;
        Node(T value, Node<T> next) {
            this.value = value;
            this.next = next;
        }
    }

    private final AtomicReference<Node<T>> head = new AtomicReference<>(null);

    public void push(T value) {
        Node<T> newHead;
        Node<T> current;
        do {
            current = head.get();
            newHead = new Node<>(value, current);
        } while (!head.compareAndSet(current, newHead));
    }

    public T pop() {
        Node<T> current;
        Node<T> next;
        do {
            current = head.get();
            if (current == null) {
                return null;
            }
            next = current.next;
        } while (!head.compareAndSet(current, next));
        return current.value;
    }

    public boolean isEmpty() {
        return head.get() == null;
    }
}
