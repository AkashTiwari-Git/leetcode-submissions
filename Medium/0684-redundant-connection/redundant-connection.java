class Solution {
    class DisjointSet{
        int[] parent, size;

        public DisjointSet(int n){
            parent = new int[n+1];
            size = new int[n+1];
            for(int i = 0; i <= n; i++){
                parent[i] = i;
                size[i] = 1;
            }
        }

        private int find(int x){
            if (parent[x] == x) return x;
            return parent[x] = find(parent[x]);
        }

        private boolean union(int u, int v){
            int pu = find(u); int pv = find(v);
            if (pu==pv) return false;
            if (size[pu] < size[pv]) {
                int t = pu;
                pu = pv;
                pv = t;
            }

            parent[pv] = pu;
            size[pu] += size[pv];
            return true;
        }
    }
    public int[] findRedundantConnection(int[][] edges) {
        // int[] ans = new int[2];
        DisjointSet set = new DisjointSet(edges.length);
        for (int[] edge : edges){
            if (set.union(edge[0], edge[1]) == false){
                return edge;
            }
        }
        return new int[0];
    }
}