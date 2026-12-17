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
    public static ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr !=null){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }
    public ListNode doubleIt(ListNode head) {
        int carry = 0;
        int sum = 0;
        ListNode l1 = reverse(head);
        ListNode l2 = l1;
        ListNode prev = null;
        while(l1 != null){
            int val = l1.val;
            sum = val+val+carry;
            if(l1 != null){
                prev = l1;
                l1.val = sum%10;
            }
            l1 = l1.next;
            carry = sum/10;
        }
        if(carry!=0){
            prev.next = new ListNode(carry);
        }
        l1 = reverse(l2);
        return l1;
    }
}