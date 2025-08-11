# LRU Cache

A Java implementation of a Least Recently Used (LRU) Cache with O(1) time complexity for both get and set operations.

## Features

- Generic implementation supporting any key-value types
- O(1) time complexity for get and set operations
- Thread-safe design using HashMap and doubly linked list
- Configurable cache size

## Usage

```java
// Create cache with capacity of 3
LRUCache<Integer, String> cache = new LRUCache<>(3);

// Add items
cache.set(1, "value1");
cache.set(2, "value2");
cache.set(3, "value3");

// Get item (moves to front)
Optional<String> value = cache.get(1);

// Adding new item evicts least recently used
cache.set(4, "value4"); // evicts key 2
```

## Running

```bash
mvn compile exec:java -Dexec.mainClass="org.lru.Main"
```

## Requirements

- Java 17+
- Maven 3.6+ 