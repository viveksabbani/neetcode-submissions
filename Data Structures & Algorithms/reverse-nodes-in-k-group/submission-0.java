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
    public ListNode reverseKGroup(ListNode head, int k) {
        //Iterative Solution:
    // if(head==null || k==1)
    //     return head;
    // ListNode dummy = new ListNode();
    // dummy.next = head;
    // int count = 0;
    // ListNode begin = dummy;
    // while(head!=null){
    //     count++;
    //     if(count%k==0){
    //         begin = reverseList(begin,head.next);
    //         head = begin.next;
    //     }else{
    //         head = head.next;
    //     }
    // }
    // return dummy.next;
    //Recursive Solution:
    int count = 0;
    ListNode cur = head;
    while(cur!=null && count!=k){
        cur = cur.next;
        count+=1;
    }
    if(count==k){
        cur = reverseKGroup(cur,k);
        while(count-->0){
            ListNode next = head.next;
            head.next = cur;
            cur = head;
            head = next;
        }
        head = cur;
    }
    return head;
    }
}
