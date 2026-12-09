class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for (char[] arr : mappings) {
            map.putIfAbsent(arr[0], new HashSet<>());
            map.get(arr[0]).add(arr[1]);
        }
        for (int i = 0; i <= s.length() - sub.length(); i++) {
            boolean match = true;
            for (int j = 0; j < sub.length(); j++) {
                char a = s.charAt(i + j);
                char b = sub.charAt(j);
                if (a != b) {
                    if (!map.containsKey(b) || !map.get(b).contains(a)) {
                        match = false;
                        break;
                    }
                }
            }
            if (match) {
                return true;
            }
        }
        return false;
    }
}