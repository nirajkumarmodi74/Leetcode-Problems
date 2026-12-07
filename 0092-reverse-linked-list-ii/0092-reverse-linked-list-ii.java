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
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;
        for(int i=1;i<left;i++){
            prev = prev.next;
        }
        ListNode curr = prev.next;
        for(int i=0;i<right-left;i++){
            ListNode newNode = curr.next;
            curr.next = newNode.next;
            newNode.next = prev.next; 
            prev.next = newNode;
        }
        return dummy.next;
    }
}
// this is also valid but space complexity is O(n).....
// if(left==1 && right==1){
//             return head;
//         }
//         int n = 0;
//         ListNode temp = head;
//         while(temp!=null){
//             temp = temp.next;
//             n++;
//         }
//         temp = head;
//         int[] arr = new int[n];
//         for(int i=0;i<n;i++){
//             arr[i] = temp.val;
//             temp = temp.next; 
//         }
//         while(left<=right){
//             int t = arr[left-1];
//             arr[left-1] = arr[right-1];
//             arr[right-1] = t;
//             left++;
//             right--;
//         }
//         temp = head;
//         for(int i=0;i<n;i++){
//             temp.val = arr[i];
//             temp = temp.next;
//         }
//         return head;