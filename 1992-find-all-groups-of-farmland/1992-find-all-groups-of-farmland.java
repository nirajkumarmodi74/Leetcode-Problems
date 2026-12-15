class Solution {
    private static int m;
    private static int n;

    public int[][] findFarmland(int[][] land) {
        m = land.length;
        n = land[0].length;
        List<int[]> ans = new ArrayList<>();
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(land[i][j]==1){
                    int r1 = i;
                    int c1 = j;
                    int[] arr = dfs(land,r1,c1);
                    ans.add(new int[]{r1,c1,arr[0],arr[1]});
                }
            }
        }
        return ans.toArray(new int[ans.size()][]);
    }
    private int[] dfs(int[][] land,int i,int j){
        if(i>=m || j>=n || land[i][j]==0){
            return new int[]{i-1,j-1};
        }
        land[i][j] = 0;
        int[] down = dfs(land,i+1,j);
        int[] right = dfs(land,i,j+1);
        // return new int[]{
        //     Math.max(i,down[0]),Math.max(j,right[1]);
        // };
        return new int[]{
            Math.max(i, down[0]),
            Math.max(j, right[1])
        };
    }
}