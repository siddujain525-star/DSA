import java.util.LinkedList;
import java.util.Queue;

class Solution {
    public int shortestPathLength(int[][] graph) {
        int n = graph.length;
        if (n == 1) return 0; // Edge case: only 1 node means 0 edges to travel

        // Target bitmask representing all nodes visited (e.g., for N=3, target is 111 in binary -> 7)
        int targetMask = (1 << n) - 1;
        
        // Queue stores arrays of [currentNode, visitedMask, distanceWalked]
        Queue<int[]> queue = new LinkedList<>();
        
        // visited[node][mask] prevents revisiting the exact same state
        boolean[][] visited = new boolean[n][1 << n];

        // The shortest path could start from ANY node, so add all nodes to the queue initially
        for (int i = 0; i < n; i++) {
            int initialMask = 1 << i;
            queue.offer(new int[]{i, initialMask, 0});
            visited[i][initialMask] = true;
        }

        // BFS traversal
        while (!queue.isEmpty()) {
            int[] curr = queue.poll();
            int node = curr[0];
            int mask = curr[1];
            int dist = curr[2];

            // If the current mask has all bits set to 1, we visited every node
            if (mask == targetMask) {
                return dist;
            }

            // Explore all neighbors
            for (int neighbor : graph[node]) {
                // Update the mask to include the neighbor using Bitwise OR
                int nextMask = mask | (1 << neighbor);

                // If we haven't reached this specific neighbor with this specific mask yet
                if (!visited[neighbor][nextMask]) {
                    visited[neighbor][nextMask] = true;
                    queue.offer(new int[]{neighbor, nextMask, dist + 1});
                }
            }
        }
        
        return 0; 
    }
}
