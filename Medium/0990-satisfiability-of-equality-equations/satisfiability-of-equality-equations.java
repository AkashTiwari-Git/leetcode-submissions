class Solution {
    class DSU{
        int[] p, s;
        private DSU(int n){
            p = new int[n+1];
            s = new int[n+1];
            for(int i = 0; i <= n; i++){
                p[i] = i; s[i] = 1;
            }
        }
        private int find(int x){
            if (p[x] == x) return x;
            return p[x] = find(p[x]);
        }

        private boolean union(int u, int v){
            int pu = find(u); int pv = find(v);
            if (pu == pv) return false; // already connected 
            if (s[pu] < s[pv]){
                int t= pu;
                pu = pv;
                pv = t;
            }
            p[pv] = pu;
            s[pu] += s[pv];
            return true;
        }
    }
    public boolean equationsPossible(String[] equations) {
        DSU set = new DSU(26);

        for (String e: equations){
            if (e.charAt(1) == '='){
                set.union(e.charAt(0) - 'a' + 1, e.charAt(3) - 'a' + 1);
            }
        }

        for (String edge : equations){
            int u = edge.charAt(0) - 'a' + 1;
            int v = edge.charAt(3) - 'a' + 1;
            char op = edge.charAt(1);
            if (op=='!' && set.find(u) == set.find(v)){
                return false;
            }
        }
        return true;
    }
}