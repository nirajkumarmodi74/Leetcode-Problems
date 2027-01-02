class Solution {
    public int secondHighest(String s) {
        int[] arr = new int[10];
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                arr[ch-'0']++;
            }
        }
        int cnt=0;
        for(int i=9;i>=0;i--){
            if(arr[i]>0){
                cnt++;
            }
            if(cnt==2){
                return i;
            }
        }
        return -1;
    }
}