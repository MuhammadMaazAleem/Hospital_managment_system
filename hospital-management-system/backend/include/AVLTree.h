#ifndef AVLTREE_H
#define AVLTREE_H

#include <iostream>
#include <algorithm>
#include <vector>
#include <functional>

// AVL Tree for Patient Records (Balanced BST)
template<typename K, typename V>
class AVLTree {
private:
    struct Node {
        K key;
        V value;
        Node* left;
        Node* right;
        int height;
        
        Node(K k, V v) : key(k), value(v), left(nullptr), right(nullptr), height(1) {}
    };
    
    Node* root;
    
    int height(Node* node) {
        return node ? node->height : 0;
    }
    
    int getBalance(Node* node) {
        return node ? height(node->left) - height(node->right) : 0;
    }
    
    Node* rightRotate(Node* y) {
        Node* x = y->left;
        Node* T2 = x->right;
        
        x->right = y;
        y->left = T2;
        
        y->height = std::max(height(y->left), height(y->right)) + 1;
        x->height = std::max(height(x->left), height(x->right)) + 1;
        
        return x;
    }
    
    Node* leftRotate(Node* x) {
        Node* y = x->right;
        Node* T2 = y->left;
        
        y->left = x;
        x->right = T2;
        
        x->height = std::max(height(x->left), height(x->right)) + 1;
        y->height = std::max(height(y->left), height(y->right)) + 1;
        
        return y;
    }
    
    Node* insert(Node* node, K key, V value) {
        if (!node) return new Node(key, value);
        
        if (key < node->key)
            node->left = insert(node->left, key, value);
        else if (key > node->key)
            node->right = insert(node->right, key, value);
        else {
            node->value = value; // Update existing
            return node;
        }
        
        node->height = 1 + std::max(height(node->left), height(node->right));
        
        int balance = getBalance(node);
        
        // Left Left Case
        if (balance > 1 && key < node->left->key)
            return rightRotate(node);
        
        // Right Right Case
        if (balance < -1 && key > node->right->key)
            return leftRotate(node);
        
        // Left Right Case
        if (balance > 1 && key > node->left->key) {
            node->left = leftRotate(node->left);
            return rightRotate(node);
        }
        
        // Right Left Case
        if (balance < -1 && key < node->right->key) {
            node->right = rightRotate(node->right);
            return leftRotate(node);
        }
        
        return node;
    }
    
    Node* search(Node* node, K key) {
        if (!node || node->key == key)
            return node;
        
        if (key < node->key)
            return search(node->left, key);
        
        return search(node->right, key);
    }
    
    void inorder(Node* node, std::vector<V>& result) {
        if (!node) return;
        inorder(node->left, result);
        result.push_back(node->value);
        inorder(node->right, result);
    }
    
    void destroy(Node* node) {
        if (!node) return;
        destroy(node->left);
        destroy(node->right);
        delete node;
    }
    
public:
    AVLTree() : root(nullptr) {}
    
    ~AVLTree() {
        destroy(root);
    }
    
    void insert(K key, V value) {
        root = insert(root, key, value);
    }
    
    V* find(K key) {
        Node* node = search(root, key);
        return node ? &(node->value) : nullptr;
    }
    
    std::vector<V> getAllValues() {
        std::vector<V> result;
        inorder(root, result);
        return result;
    }
    
    std::vector<V> inorderValues() {
        std::vector<V> result;
        inorder(root, result);
        return result;
    }
    
    bool search(const K& key, V& value) {
        Node* node = search(root, key);
        if (node) {
            value = node->value;
            return true;
        }
        return false;
    }
    
    size_t size() const {
        return nodeCount(root);
    }
    
    bool isEmpty() {
        return root == nullptr;
    }
    
private:
    size_t nodeCount(Node* node) const {
        if (!node) return 0;
        return 1 + nodeCount(node->left) + nodeCount(node->right);
    }
};

#endif // AVLTREE_H
