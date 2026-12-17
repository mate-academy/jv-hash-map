
package core.basesyntax;

import java.util.Objects;

public class MyHashMap<K, V> implements MyMap<K, V> {
    private static final int DEFAULT_CAPACITY = 16;
    private static final float LOAD_FACTOR = 0.75f;
    private static final int GROWTH_FACTOR = 2;

    private Node<K, V>[] table;
    private int size;

    public MyHashMap() {
        table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
    }

    @Override
    public void put(K key, V value) {
        int hash = key == null ? 0 : key.hashCode();
        int index = Math.floorMod(hash, table.length);

        Node<K, V> current = table[index];
        Node<K, V> previous = null;

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                current.value = value;
                return;
            }

            previous = current;
            current = current.next;
        }

        Node<K, V> newNode = new Node<>(key, value);

        if (previous == null) {
            table[index] = newNode;
        } else {
            previous.next = newNode;
        }

        size++;

        if (size > table.length * LOAD_FACTOR) {
            resize();
        }
    }

    @Override
    public V getValue(K key) {
        int hash = key == null ? 0 : key.hashCode();
        int index = Math.floorMod(hash, table.length);

        Node<K, V> current = table[index];

        while (current != null) {
            if (Objects.equals(current.key, key)) {
                return current.value;
            }

            current = current.next;
        }

        return null;
    }

    @Override
    public int getSize() {
        return size;
    }

    private void resize() {
        Node<K, V>[] newTable =
                (Node<K, V>[]) new Node[table.length * GROWTH_FACTOR];

        for (int bucketIndex = 0; bucketIndex < table.length; bucketIndex++) {

            Node<K, V> current = table[bucketIndex];

            while (current != null) {
                Node<K, V> next = current.next;

                int hash = current.key == null
                        ? 0 : current.key.hashCode();

                int index = Math.floorMod(hash, newTable.length);

                current.next = newTable[index];
                newTable[index] = current;

                current = next;
            }
        }

        table = newTable;
    }

    private static class Node<K, V> {
        private K key;
        private V value;
        private Node<K, V> next;

        private Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }
}
