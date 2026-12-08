class Solution {
    public int[] intersect(int[] nums1, int[] nums2) {
        int[] arr1 = new int[1001];
        int[] arr2 = new int[1001];
        for (int i : nums1) {
            arr1[i]++;
        }
        for (int i : nums2) {
            arr2[i]++;
        }
        int n1 = nums1.length;
        int n2 = nums2.length;
        int min = Math.min(n1, n2);
        boolean val;
        val = min == n1 ? true : false;
        ArrayList<Integer> res = new ArrayList<>();
        for (int i : nums1) {
            if (arr1[i] != 0 && arr2[i] != 0) {
                res.add(i);
                arr1[i]--;
                arr2[i]--;
            }
        }
        int[] arr = new int[res.size()];
        int idx = 0;
        for(int i : res){
            arr[idx++] = i;
        }
        return arr;
    }
}