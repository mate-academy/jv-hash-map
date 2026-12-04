package core.basesyntax;

public class MyHashMap<K, V> implements MyMap<K, V> {

    private static final int DEFAULT_CAPACITY = 16;
    private static final float DEFAULT_LOAD_FACTORY = 0.75f;
    private static final int RESIZE_MULTIPLAYER = 2;
    private int size;
    private Node<K, V>[] table;

    public MyHashMap() {
        table = (Node<K, V>[]) new Node[DEFAULT_CAPACITY];
        size = 0;
    }

    @Override
    public void put(K key, V value) {
        int index = index(key, table.length);
        Node<K, V> nodeOldTable;
        if (table[index] != null) {
            nodeOldTable = table[index];
            do {
                if ((nodeOldTable.key == key) || (nodeOldTable.key != null
                        && nodeOldTable.key.equals(key))) {
                    nodeOldTable.value = value;
                    return;
                }
                if (nodeOldTable.next == null) {
                    nodeOldTable.next = new Node<>(key, value, null);
                    break;
                }
            } while ((nodeOldTable = nodeOldTable.next) != null);
        } else {
            nodeOldTable = new Node<>(key, value, null);
            table[index] = nodeOldTable;
        }
        int threshold = (int) (table.length * DEFAULT_LOAD_FACTORY);
        if (++size > threshold) {
            resize();
        }
    }

    private void resize() {
        int newCapacity = table.length * RESIZE_MULTIPLAYER;
        Node<K, V>[] newTable = (Node<K, V>[]) new Node[newCapacity];
        Node<K, V> nodeOldTable;
        for (int index = 0; index < table.length; index++) {
            if (table[index] != null) {
                nodeOldTable = table[index];
                while (nodeOldTable != null) {
                    int newIndex = index(nodeOldTable.key, newCapacity);
                    Node<K, V> nodeNewTable;
                    if (newTable[newIndex] != null) {
                        nodeNewTable = newTable[newIndex];
                        while (nodeNewTable.next != null) {
                            nodeNewTable = nodeNewTable.next;
                        }
                        nodeNewTable.next = new Node<>(nodeOldTable.key, nodeOldTable.value, null);
                    } else {
                        newTable[newIndex] = new Node<>(nodeOldTable.key, nodeOldTable.value, null);
                    }
                    nodeOldTable = nodeOldTable.next;
                }
            }
        }
        table = newTable;
    }

    @Override
    public V getValue(K key) {
        int index = index(key, table.length);
        Node<K, V> node = table[index];
        if (node != null) {
            do {
                if ((node.key == key) || (node.key != null && node.key.equals(key))) {
                    return node.value;
                }
            } while ((node = node.next) != null);
        }
        return null;
    }

    @Override
    public int getSize() {
        return size;
    }

    public class Node<K, V> {

        private K key;
        private V value;
        private Node<K, V> next;

        public Node(K key, V value, Node<K, V> next) {
            this.key = key;
            this.value = value;
            this.next = next;
        }
    }

    private int index(K key, int capacity) {
        int hash = key == null ? 0 : key.hashCode();
        return Math.floorMod(hash, capacity);
    }
}
