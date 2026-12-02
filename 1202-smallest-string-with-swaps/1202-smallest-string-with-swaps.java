class Solution {
    private int[] parent;

    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        int n = s.length();
        parent = new int[n];
        
        // Initialize each index as its own parent
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        // Union connected indices
        for (List<Integer> pair : pairs) {
            union(pair.get(0), pair.get(1));
        }

        // Group characters by their component's root parent using a min-heap (PriorityQueue)
        Map<Integer, PriorityQueue<Character>> componentMap = new HashMap<>();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            componentMap.putIfAbsent(root, new PriorityQueue<>());
            componentMap.get(root).offer(s.charAt(i));
        }

        // Build the lexicographically smallest string
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < n; i++) {
            int root = find(i);
            result.append(componentMap.get(root).poll());
        }

        return result.toString();
    }

    // Find with path compression
    private int find(int x) {
        if (parent[x] != x) {
            parent[x] = find(parent[x]);
        }
        return parent[x];
    }

    // Union two sets
    private void union(int x, int y) {
        int rootX = find(x);
        int rootY = find(y);
        if (rootX != rootY) {
            parent[rootX] = rootY;
        }
    }
}