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
    public ListNode swapNodes(ListNode head, int k) {
        ListNode first = head;
        for(int i=1;i<=k-1;i++){
            first = first.next;
        }
        ListNode last = first.next;
        ListNode temp = head;
        while(last!=null){
            last = last.next;
            temp = temp.next;
        }
        int t = first.val;
        first.val = temp.val;
        temp.val = t;
        return head;
    }
}