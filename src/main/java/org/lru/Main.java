package org.lru;


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        LRUCache<Integer,String> cache = new LRUCache<>(3);

        cache.set(1,"devansh");
        cache.set(2,"tanuj");
        cache.set(3,"vedansh");

        System.out.println(cache.get(3));
        cache.set(2,"devu");
        cache.set(5,"vedu");
        cache.set(3,"vedu123");
        System.out.println(cache.get(5));
        System.out.println(cache.get(1));
        System.out.println(cache.get(2));

    }
}