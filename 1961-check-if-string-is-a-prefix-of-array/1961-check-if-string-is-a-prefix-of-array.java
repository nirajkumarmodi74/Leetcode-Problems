class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        StringBuilder sb = new StringBuilder();
        for(String word:words){
            sb.append(word);
            if(sb.length()>n){
                return false;
            }
            if(sb.toString().equals(s)){
                return true;
            }
        }
        return false;
    }
}