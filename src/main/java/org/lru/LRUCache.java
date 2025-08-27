package org.lru;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class LRUCache<K, V> implements Cache<K, V> {

    private int size;
    private Map<K, LinkedListNode<CacheElement<K, V>>> linkedListNodeMap;

    private DoublyLinkedList<CacheElement<K, V>> doublyLinkedList;

    LRUCache(int size) {
        this.size = size;
        this.linkedListNodeMap = new HashMap<>(size);
        this.doublyLinkedList = new DoublyLinkedList<>();
    }


    @Override
    public Boolean set(K key, V value) {
        CacheElement<K, V> cacheElement = new CacheElement<>(key, value);
        LinkedListNode<CacheElement<K, V>> node = new LinkedListNode<>(cacheElement);
        if (linkedListNodeMap.containsKey(key)) {
            LinkedListNode<CacheElement<K,V>> existingNode = linkedListNodeMap.get(key);
            existingNode.data.value = node.data.value;
            node = doublyLinkedList.moveToFront(existingNode);
        } else {
            System.out.println("Current Size of Cache :"+ size);
            if (linkedListNodeMap.size() == size) {
                LinkedListNode<CacheElement<K, V>> removedLastNode = doublyLinkedList.removeLastNode();
                System.out.println("Last Element Removed " + removedLastNode.data.key);
                linkedListNodeMap.remove(removedLastNode.data.key);
            }
            doublyLinkedList.addFirst(node);
        }
        linkedListNodeMap.put(key, node);
        return !node.isEmpty();
    }


    @Override
    public Optional<V> get(K key) {
        LinkedListNode<CacheElement<K,V>> linkedListNode = linkedListNodeMap.get(key);
        if(linkedListNode != null && !linkedListNode.isEmpty()) {
            doublyLinkedList.moveToFront(linkedListNode);
            return Optional.of(linkedListNode.data.value());
        }
        return Optional.empty();
    }

    @Override
    public int size() {
        return 0;
    }

    @Override
    public boolean isEmpty() {
        return false;
    }

    @Override
    public void clear() {

    }
}
