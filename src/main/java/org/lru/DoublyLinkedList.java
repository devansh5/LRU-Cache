package org.lru;

public class DoublyLinkedList<T> {
    T data;
    LinkedListNode<T> head;
    LinkedListNode<T> tail;

    public DoublyLinkedList() {
        this.head = null;
        this.tail = null;
    }

    public void addFirst(LinkedListNode<T> node) {
        if (node == null) return;

        node.prev = null;
        node.next = head;
        if (head != null) {
            head.prev = node;
        }
        head = node;

        if (tail == null) {
            tail = head;
        }
    }

    public void remove(LinkedListNode<T> node) {

        if (node == null) return;

        if (node.prev != null) {
            node.prev.next = node.next;
        } else {
            head = node.next;
        }

        if (node.next!=null) {
            node.next.prev = node.prev;
        } else {
            tail = node.prev;
        }
        node.prev = null;
        node.next = null;
    }

    public LinkedListNode<T> moveToFront(LinkedListNode<T> node) {
        remove(node);
        addFirst(node);
        return node;
    }


    public LinkedListNode<T> removeLastNode(){
        if (tail == null) return null;
        LinkedListNode<T> node = tail ;
        remove(tail);
        return node;
    }

    public Boolean isEmpty() {
        return head == null;
    }
}
