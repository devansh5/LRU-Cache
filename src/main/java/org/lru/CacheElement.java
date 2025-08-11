package org.lru;

public class CacheElement<K,V> {

    K key;
    V value;


    CacheElement(K key, V value) {
        this.key = key;
        this.value = value;
    }

    public V value() {
        return value;
    }
}
