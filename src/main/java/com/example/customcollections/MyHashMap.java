package com.example.customcollections;

public class MyHashMap {
    private static class Node {
        Object key;
        Object value;
        Node next;

        Node(Object key, Object value) {
            this.key = key;
            this.value = value;
        }
    }

    private Node[] buckets;
    private int size;
    private static final int CAPACITY = 16;

    public MyHashMap() {
        buckets = new Node[CAPACITY];
    }

    private int hash(Object key) {
        return (key == null) ? 0 : Math.abs(key.hashCode() % CAPACITY);
    }

    public void put(Object key, Object value) {
        int index = hash(key);
        Node current = buckets[index];

        if (current == null) {
            buckets[index] = new Node(key, value);
            size++;
            return;
        }

        Node prev = null;
        while (current != null) {
            if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
                current.value = value;
                return;
            }
            prev = current;
            current = current.next;
        }
        prev.next = new Node(key, value);
        size++;
    }

    public Object get(Object key) {
        int index = hash(key);
        Node current = buckets[index];
        while (current != null) {
            if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
                return current.value;
            }
            current = current.next;
        }
        return null;
    }

    public void remove(Object key) {
        int index = hash(key);
        Node current = buckets[index];
        Node prev = null;

        while (current != null) {
            if ((key == null && current.key == null) || (key != null && key.equals(current.key))) {
                if (prev == null) {
                    buckets[index] = current.next;
                } else {
                    prev.next = current.next;
                }
                size--;
                return;
            }
            prev = current;
            current = current.next;
        }
    }

    public void clear() {
        buckets = new Node[CAPACITY];
        size = 0;
    }

    public int size() {
        return size;
    }
}