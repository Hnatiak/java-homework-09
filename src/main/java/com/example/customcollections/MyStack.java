package com.example.customcollections;

public class MyStack {
    private Object[] elements;
    private int size;

    public MyStack() {
        elements = new Object[10];
    }

    public void push(Object value) {
        if (size == elements.length) {
            resize();
        }
        elements[size++] = value;
    }

    public Object peek() {
        if (size == 0) return null;
        return elements[size - 1];
    }

    public Object pop() {
        if (size == 0) return null;
        Object value = elements[--size];
        elements[size] = null;
        return value;
    }

    public void remove(int index) {
        checkIndex(index);
        for (int i = index; i < size - 1; i++) {
            elements[i] = elements[i + 1];
        }
        elements[--size] = null;
    }

    public void clear() {
        elements = new Object[10];
        size = 0;
    }

    public int size() {
        return size;
    }

    private void resize() {
        Object[] newArr = new Object[elements.length * 2];
        for (int i = 0; i < elements.length; i++) newArr[i] = elements[i];
        elements = newArr;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }
}