import java.util.Iterator;

/** Singly linked list buatan sendiri (pengganti java.util.LinkedList/ArrayList). */
public class LinkedList<T> implements Iterable<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) { this.data = data; }
    }

    private Node<T> head, tail;
    private int size;

    /** Tambah di akhir list, O(1) karena menyimpan tail. */
    public void add(T data) {
        Node<T> n = new Node<>(data);
        if (head == null) head = tail = n;
        else { tail.next = n; tail = n; }
        size++;
    }

    /** Cari elemen secara linear, O(n). */
    public boolean contains(T data) {
        for (Node<T> n = head; n != null; n = n.next)
            if (n.data.equals(data)) return true;
        return false;
    }

    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<T>() {
            Node<T> cur = head;
            public boolean hasNext() { return cur != null; }
            public T next() { T d = cur.data; cur = cur.next; return d; }
        };
    }
}
