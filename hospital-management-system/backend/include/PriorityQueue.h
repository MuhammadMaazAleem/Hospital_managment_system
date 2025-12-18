#ifndef PRIORITYQUEUE_H
#define PRIORITYQUEUE_H

#include <vector>
#include <stdexcept>
#include <functional>

template<typename T, typename Compare = std::less<T>>
class PriorityQueue {
private:
    std::vector<T> heap;
    Compare comp;
    
    void heapifyUp(size_t index) {
        while (index > 0) {
            size_t parent = (index - 1) / 2;
            if (!comp(heap[index], heap[parent])) {
                break;
            }
            std::swap(heap[index], heap[parent]);
            index = parent;
        }
    }
    
    void heapifyDown(size_t index) {
        size_t size = heap.size();
        while (true) {
            size_t smallest = index;
            size_t left = 2 * index + 1;
            size_t right = 2 * index + 2;
            
            if (left < size && comp(heap[left], heap[smallest])) {
                smallest = left;
            }
            if (right < size && comp(heap[right], heap[smallest])) {
                smallest = right;
            }
            
            if (smallest == index) {
                break;
            }
            
            std::swap(heap[index], heap[smallest]);
            index = smallest;
        }
    }
    
public:
    PriorityQueue() {}
    
    void push(const T& value) {
        heap.push_back(value);
        heapifyUp(heap.size() - 1);
    }
    
    T pop() {
        if (empty()) {
            throw std::runtime_error("Priority queue is empty");
        }
        
        T result = heap[0];
        heap[0] = heap.back();
        heap.pop_back();
        
        if (!empty()) {
            heapifyDown(0);
        }
        
        return result;
    }
    
    const T& top() const {
        if (empty()) {
            throw std::runtime_error("Priority queue is empty");
        }
        return heap[0];
    }
    
    bool empty() const {
        return heap.empty();
    }
    
    size_t size() const {
        return heap.size();
    }
    
    std::vector<T> getAllElements() const {
        return heap;
    }
    
    void clear() {
        heap.clear();
    }
};

#endif
