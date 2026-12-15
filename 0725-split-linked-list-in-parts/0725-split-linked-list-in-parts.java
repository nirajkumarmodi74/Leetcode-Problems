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
    public ListNode[] splitListToParts(ListNode head, int k) {
        ListNode[] arr = new ListNode[k];
        int len = 0;
        ListNode temp = head;
        while(temp!=null){
            len++;
            temp = temp.next;
        }
        ListNode prev = null;
        ListNode curr = head;
        int baseSize = len/k;
        int extraNodes = len%k;
        for(int part=0;part<k;part++){
            if(curr==null){
                arr[part] = null;
                continue;
            }
            arr[part] = curr;
            int w = baseSize + (extraNodes>0?1:0);
            extraNodes--;
            for(int i=0;i<w;i++){
                prev = curr;
                curr = curr.next;
            }
            prev.next = null;
            prev = null;
        }
        return arr;
    }
}