/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int[] nodesBetweenCriticalPoints(ListNode head) {
       int cnt = 1;
       ListNode curr = head.next;
       ListNode prev = head;
       List<Integer> arr = new ArrayList<>();
       while(curr != null && curr.next!=null){
        if(curr.val>prev.val && curr.val>curr.next.val){
            arr.add(cnt);
        }
        if(curr.val<prev.val && curr.val<curr.next.val){
            arr.add(cnt);
        }
        curr =curr.next;
        prev = prev.next;
        cnt++;
       }
       int min = Integer.MAX_VALUE;
       int n = arr.size();
       if(n<2){
        return new int[]{-1,-1};
       }
       for(int i=1;i<n;i++){
        min = Math.min(min,arr.get(i)-arr.get(i-1));
       } 
       int max = arr.get(n-1)-arr.get(0);
       return new int[]{min,max};
    }
}