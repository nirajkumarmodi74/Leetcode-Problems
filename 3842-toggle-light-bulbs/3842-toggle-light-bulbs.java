class Solution {
    public static List<Integer> ans;
    public static void help(List<Integer> bulbs){
        int[] arr = new int[101];
        for(int i:bulbs){
            arr[i]++; 
        }
        for(int j=0;j<101;j++){
            int i = arr[j];
            if(i%2!=0){
                ans.add(j);
            }
        }
    }
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        ans = new ArrayList<>();
        help(bulbs);
        return ans;
    }
}