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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode l = l1, r = l2, c = null;
        int sum,carry=0;
        while(l!=null && r!=null){
            c = l;
            sum = l.val+r.val+carry;
            carry = sum/10;
            sum=sum%10;
            c.val = sum;
            l = l.next;
            r = r.next;
        }
        
        while(l!=null){
            c = l;
            sum = l.val+carry;
            carry = sum/10;
            sum=sum%10;
            c.val = sum;
            l = l.next;
        }
        if(r!=null){
            c.next = r;
        }
        while(r!=null){
            c = r;
            sum = r.val+carry;
            carry = sum/10;
            sum=sum%10;
            c.val = sum;
            r = r.next;
        }
        if(carry!=0){
            c.next = new ListNode(carry);
            c = c.next;
        }
        return l1;
    }
}
