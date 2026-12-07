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
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null){
            return head;
        }
        int n = 0;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            n++;
        }
        k = k%n;
        temp = head;
        ListNode ans = head;
        for(int i=0;i<k;i++){
            ans = rotate(ans);
        }
        return ans;
    }
    private static ListNode rotate(ListNode head){
        ListNode temp = head;
        while(temp.next.next!=null){
            temp = temp.next;
        }
        ListNode last = temp;
        ListNode next = last.next;
        System.out.println(head.val);
        last.next = null;
        next.next = head;
        return next;
    }
}