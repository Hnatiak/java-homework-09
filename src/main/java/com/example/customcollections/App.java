package com.example.customcollections;

public class App {
    public static void main(String[] args) {
        MyArrayList list = new MyArrayList();
        list.add("Hello");
        list.add("World");
        System.out.println("ArrayList size: " + list.size());
        System.out.println("Element 1: " + list.get(1));

        MyLinkedList linked = new MyLinkedList();
        linked.add(10);
        linked.add(20);
        linked.add(30);
        System.out.println("LinkedList get(1): " + linked.get(1));

        MyQueue queue = new MyQueue();
        queue.add("A");
        queue.add("B");
        System.out.println("Queue peek: " + queue.peek());
        System.out.println("Queue poll: " + queue.poll());

        MyStack stack = new MyStack();
        stack.push("X");
        stack.push("Y");
        System.out.println("Stack peek: " + stack.peek());
        System.out.println("Stack pop: " + stack.pop());

        MyHashMap map = new MyHashMap();
        map.put("key1", "value1");
        map.put("key2", "value2");
        System.out.println("HashMap get(key1): " + map.get("key1"));
        map.remove("key1");
        System.out.println("HashMap size: " + map.size());
    }
}