class Solution {
    public boolean val(char ch,Stack<Character> st){
        if(st.isEmpty()){
            return false;
        }
        char peek = st.peek();
        int ans = Math.abs(ch-peek);
        return ans == 1 || ans == 25;
    }
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if(val(ch,st)){
                st.pop();
            }else{
                st.push(ch);
            }
        }
        StringBuilder sb = new StringBuilder();
        for(char ch : st){
            sb.append(ch);
        }
        return sb.toString();
    }
}