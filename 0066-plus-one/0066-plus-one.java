class Solution {
    public int[] plusOne(int[] digits) {
        StringBuilder sb = new StringBuilder();
        int carry = 1;
        for(int i=digits.length-1;i>=0;i--){
            int sum = carry+digits[i];
            sb.append(sum%10);
            carry = sum/10;
        // System.out.println(sum);
        }
        if(carry!=0){
            sb.append(carry);
        }
        int n = sb.length();
        int[] arr = new int[n];
        int idx = 0;
        for(int i=n-1;i>=0;i--){
            arr[idx++] = sb.charAt(i)-'0';
        }
        return arr;
    }
}