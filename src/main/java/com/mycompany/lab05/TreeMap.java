package com.mycompany.lab05;

import java.util.ArrayList;
import java.util.List;

// Вариант 5: упрощённое бинарное дерево поиска; ключом служит площадь квартиры.
public class TreeMap<K extends Comparable<K>, V> {
    private Node<K, V> root;
    private int size;

    private static class Node<K, V> {
        K key;
        V value;
        Node<K, V> left;
        Node<K, V> right;

        Node(K key, V value) {
            this.key = key;
            this.value = value;
        }
    }

    public void put(K key, V value) {
        if (key == null) throw new IllegalArgumentException("Ключ не может быть null");
        if (root == null) {
            root = new Node<>(key, value);
            size++;
            return;
        }
        Node<K, V> current = root;
        while (true) {
            int comparison = key.compareTo(current.key);
            if (comparison == 0) {
                current.value = value;
                return;
            }
            if (comparison < 0) {
                if (current.left == null) {
                    current.left = new Node<>(key, value);
                    size++;
                    return;
                }
                current = current.left;
            } else {
                if (current.right == null) {
                    current.right = new Node<>(key, value);
                    size++;
                    return;
                }
                current = current.right;
            }
        }
    }

    public V get(K key) {
        Node<K, V> node = findNode(key);
        return node == null ? null : node.value;
    }

    public boolean containsKey(K key) { return findNode(key) != null; }
    public int size() { return size; }
    public boolean isEmpty() { return size == 0; }

    private Node<K, V> findNode(K key) {
        if (key == null) throw new IllegalArgumentException("Ключ не может быть null");
        Node<K, V> current = root;
        while (current != null) {
            int comparison = key.compareTo(current.key);
            if (comparison == 0) return current;
            current = comparison < 0 ? current.left : current.right;
        }
        return null;
    }

    public List<K> keys() {
        List<K> result = new ArrayList<>();
        collectKeys(root, result);
        return result;
    }

    private void collectKeys(Node<K, V> node, List<K> result) {
        if (node == null) return;
        collectKeys(node.left, result);
        result.add(node.key);
        collectKeys(node.right, result);
    }
}
