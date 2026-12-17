class Solution {
    int edgeCount = 0;
    public boolean validTree(int n, int[][] edges) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n;i++) {
            adj.add(new ArrayList<>());
        }

        for(int[] x: edges) {
            int u = x[0];
            int v = x[1];
            adj.get(u).add(v);
            adj.get(v).add(u);
        }

        boolean[] visited = new boolean[n];
        for(int i=0;i<n;i++) {
            if(!visited[i]) {
                if(DFS(i, -1, adj, visited)) {
                    return false;
                }
            }
        }

        return edgeCount == n-1;
    }

    private boolean DFS(int u, int parent, ArrayList<ArrayList<Integer>> adj, boolean[] visited) {
        visited[u] = true;
        for(int v: adj.get(u)) {
            if(!visited[v]) {
                edgeCount++;
                if(DFS(v, u, adj, visited)) {
                    return true;
                }
            } else if(v != parent) {
                return true;
            }
        }

        return false;
    }
}
