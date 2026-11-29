class Solution {
    int[] parent;
    int[] rank;
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        rank = new int[n];
        for(int i=0;i<n;i++){
            parent[i] = i;
        }
        boolean[] result = new boolean[requests.length];
        for(int i=0;i<requests.length;i++){
            int u = requests[i][0];
            int v = requests[i][1];

            int rootU = findParent(u);
            int rootV = findParent(v);
            boolean con = true;
            if(rootU != rootV){
                for(int[] res:restrictions){
                    int rootX = findParent(res[0]);
                    int rootY = findParent(res[1]);
                    if((rootX == rootU && rootY == rootV)|| (rootX==rootV && rootY==rootU)){
                        con = false;
                        break;
                    }
                }
            }
            if(con){
                union(u,v);
            }
            result[i] = con;
        }
        return result;
    }
    void union(int x, int y){
        int xParent = findParent(x);
        int yParent = findParent(y);
        if(xParent==yParent){
            return;
        }
        if(rank[xParent] > rank[yParent]){
            parent[yParent] = xParent;
        }else if(rank[xParent] < rank[yParent]){
            parent[xParent] = yParent;
        }else{
            parent[xParent] = yParent;
            rank[yParent]++;
        }
    }
    int findParent(int x){
        if(x==parent[x]){
            return x;
        }
        return parent[x] = findParent(parent[x]);
    }
}