#ifndef HASHMAP_H
#define HASHMAP_H

#include <vector>
#include <list>
#include <string>
#include <functional>
#include <stdexcept>

template<typename K, typename V>
class HashMap {
private:
    static const size_t DEFAULT_CAPACITY = 1000;
    static constexpr double LOAD_FACTOR = 0.75;
    
    struct HashNode {
        K key;
        V value;
        HashNode(const K& k, const V& v) : key(k), value(v) {}
    };
    
    std::vector<std::list<HashNode>> table;
    size_t currentSize;
    size_t capacity;
    
    size_t hashFunction(const K& key) const {
        return std::hash<K>{}(key) % capacity;
    }
    
    void rehash() {
        std::vector<std::list<HashNode>> oldTable = table;
        capacity *= 2;
        table.clear();
        table.resize(capacity);
        currentSize = 0;
        
        for (const auto& bucket : oldTable) {
            for (const auto& node : bucket) {
                insert(node.key, node.value);
            }
        }
    }
    
public:
    HashMap(size_t cap = DEFAULT_CAPACITY) : capacity(cap), currentSize(0) {
        table.resize(capacity);
    }
    
    void insert(const K& key, const V& value) {
        if ((double)currentSize / capacity >= LOAD_FACTOR) {
            rehash();
        }
        
        size_t index = hashFunction(key);
        
        // Update if key exists
        for (auto& node : table[index]) {
            if (node.key == key) {
                node.value = value;
                return;
            }
        }
        
        table[index].emplace_back(key, value);
        currentSize++;
    }
    
    bool find(const K& key, V& value) const {
        size_t index = hashFunction(key);
        for (const auto& node : table[index]) {
            if (node.key == key) {
                value = node.value;
                return true;
            }
        }
        return false;
    }
    
    bool remove(const K& key) {
        size_t index = hashFunction(key);
        auto& bucket = table[index];
        
        for (auto it = bucket.begin(); it != bucket.end(); ++it) {
            if (it->key == key) {
                bucket.erase(it);
                currentSize--;
                return true;
            }
        }
        return false;
    }
    
    std::vector<V> getAllValues() const {
        std::vector<V> result;
        for (const auto& bucket : table) {
            for (const auto& node : bucket) {
                result.push_back(node.value);
            }
        }
        return result;
    }
    
    std::vector<K> getAllKeys() const {
        std::vector<K> result;
        for (const auto& bucket : table) {
            for (const auto& node : bucket) {
                result.push_back(node.key);
            }
        }
        return result;
    }
    
    size_t size() const { return currentSize; }
    bool empty() const { return currentSize == 0; }
    void clear() {
        table.clear();
        table.resize(capacity);
        currentSize = 0;
    }
};

#endif
