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
    public ListNode reverse(ListNode head){
        ListNode curr = head;
        ListNode prev = null;
        while(curr!=null){
            ListNode forward = curr.next;
            curr.next = prev;
            prev = curr;
            curr = forward;
        }
        return prev;
    }
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode num1 = reverse(l1);
        ListNode num2 = reverse(l2);
        ArrayList<Integer> res = new ArrayList<>();
        int carry = 0;
        while(num1!=null && num2!=null){
            int n1 = num1.val+num2.val+carry;
            res.add(n1%10);
            carry = n1/10;
            num1 = num1.next;
            num2 = num2.next;
        }
        while(num1!=null){
            int n1 = num1.val+carry;
            res.add(n1%10);
            carry = n1/10;
            num1 = num1.next;
        }
        while(num2!=null){
            int n1 = num2.val+carry;
            res.add(n1%10);
            carry = n1/10;
            num2 = num2.next;
        }
        if(carry!=0){
            res.add(carry);
        }
        Collections.reverse(res);
        ListNode ans = new ListNode(res.get(0));
        ListNode temp = ans;
        for(int i=1;i<res.size();i++){
            temp.next = new ListNode(res.get(i));
            temp = temp.next;
        }
        return ans;
    }
}