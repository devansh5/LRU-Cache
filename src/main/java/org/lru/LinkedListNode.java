package org.lru;

public class LinkedListNode<T> {
    T data;
    LinkedListNode<T> prev;
    LinkedListNode<T> next;

    LinkedListNode(T data) {
        this.data = data;
    }

    public boolean isEmpty() {
        return data == null;
    }


}
