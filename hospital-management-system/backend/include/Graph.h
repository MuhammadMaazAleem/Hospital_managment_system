#ifndef GRAPH_H
#define GRAPH_H

#include <vector>
#include <unordered_map>
#include <queue>
#include <limits>
#include <algorithm>
#include <string>

class Graph {
private:
    std::unordered_map<std::string, std::unordered_map<std::string, double>> adjacencyList;
    
public:
    void addVertex(const std::string& vertex) {
        if (adjacencyList.find(vertex) == adjacencyList.end()) {
            adjacencyList[vertex] = std::unordered_map<std::string, double>();
        }
    }
    
    void addEdge(const std::string& from, const std::string& to, double weight = 1.0) {
        addVertex(from);
        addVertex(to);
        adjacencyList[from][to] = weight;
        adjacencyList[to][from] = weight; // Undirected graph
    }
    
    std::vector<std::string> getVertices() const {
        std::vector<std::string> vertices;
        for (const auto& pair : adjacencyList) {
            vertices.push_back(pair.first);
        }
        return vertices;
    }
    
    std::vector<std::string> getNeighbors(const std::string& vertex) const {
        std::vector<std::string> neighbors;
        auto it = adjacencyList.find(vertex);
        if (it != adjacencyList.end()) {
            for (const auto& pair : it->second) {
                neighbors.push_back(pair.first);
            }
        }
        return neighbors;
    }
    
    // Dijkstra's Algorithm for shortest path
    std::pair<double, std::vector<std::string>> dijkstra(const std::string& start, const std::string& end) {
        std::unordered_map<std::string, double> distances;
        std::unordered_map<std::string, std::string> previous;
        std::unordered_map<std::string, bool> visited;
        
        // Initialize distances
        for (const auto& pair : adjacencyList) {
            distances[pair.first] = std::numeric_limits<double>::infinity();
        }
        distances[start] = 0;
        
        // Priority queue: (distance, vertex)
        auto cmp = [](const std::pair<double, std::string>& a, const std::pair<double, std::string>& b) {
            return a.first > b.first;
        };
        std::priority_queue<std::pair<double, std::string>,
                          std::vector<std::pair<double, std::string>>,
                          decltype(cmp)> pq(cmp);
        
        pq.push({0, start});
        
        while (!pq.empty()) {
            auto top = pq.top();
            double dist = top.first;
            std::string current = top.second;
            pq.pop();
            
            if (visited[current]) continue;
            visited[current] = true;
            
            if (current == end) break;
            
            for (const auto& neighborPair : adjacencyList[current]) {
                const std::string& neighbor = neighborPair.first;
                double weight = neighborPair.second;
                double newDist = distances[current] + weight;
                if (newDist < distances[neighbor]) {
                    distances[neighbor] = newDist;
                    previous[neighbor] = current;
                    pq.push({newDist, neighbor});
                }
            }
        }
        
        // Reconstruct path
        std::vector<std::string> path;
        if (distances[end] != std::numeric_limits<double>::infinity()) {
            std::string current = end;
            while (current != start) {
                path.push_back(current);
                current = previous[current];
            }
            path.push_back(start);
            std::reverse(path.begin(), path.end());
        }
        
        return {distances[end], path};
    }
    
    // BFS for room availability check
    std::vector<std::string> bfs(const std::string& start) {
        std::vector<std::string> result;
        std::unordered_map<std::string, bool> visited;
        std::queue<std::string> q;
        
        q.push(start);
        visited[start] = true;
        
        while (!q.empty()) {
            std::string current = q.front();
            q.pop();
            result.push_back(current);
            
            for (const auto& neighborPair : adjacencyList[current]) {
                const std::string& neighbor = neighborPair.first;
                if (!visited[neighbor]) {
                    visited[neighbor] = true;
                    q.push(neighbor);
                }
            }
        }
        
        return result;
    }
    
    // DFS for connectivity check
    void dfsUtil(const std::string& vertex, std::unordered_map<std::string, bool>& visited,
                 std::vector<std::string>& result) {
        visited[vertex] = true;
        result.push_back(vertex);
        
        for (const auto& neighborPair : adjacencyList[vertex]) {
            const std::string& neighbor = neighborPair.first;
            if (!visited[neighbor]) {
                dfsUtil(neighbor, visited, result);
            }
        }
    }
    
    std::vector<std::string> dfs(const std::string& start) {
        std::vector<std::string> result;
        std::unordered_map<std::string, bool> visited;
        dfsUtil(start, visited, result);
        return result;
    }
    
    size_t vertexCount() const {
        return adjacencyList.size();
    }
};

#endif
