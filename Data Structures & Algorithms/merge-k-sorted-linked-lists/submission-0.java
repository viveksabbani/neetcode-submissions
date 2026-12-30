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
    public ListNode mergeKLists(ListNode[] lists) {
        ListNode head = new ListNode();
        ListNode cur = head;
        // Map<Integer,Integer> map = new HashMap();
        // while(true){
        //     ListNode node = minListNode(lists);
        //     if(node.val==Integer.MAX_VALUE)
        //         break;
        //     cur.next = node;
        //     cur = cur.next;
        // }
        PriorityQueue<ListNode> pq = new PriorityQueue<>((a,b)->a.val-b.val);
        for(ListNode node : lists){
            if(node!=null)
                pq.add(node);
        }
        while(pq.size()!=0){
            ListNode node = pq.remove();
            if(node.next!=null)
                pq.add(node.next);
            cur.next = node;
            cur = cur.next;
        }
        return head.next;
    }

    // private ListNode minListNode(ListNode[] lists){
    //     ListNode result = new ListNode(Integer.MAX_VALUE);
    //     int index = 0;
    //     for(int i=0;i<lists.length;i++){
    //         if(lists[i]!=null && lists[i].val<=result.val){
    //             result = lists[i];
    //             index = i;
    //         }
    //     }
    //     if(result.val!=Integer.MAX_VALUE)
    //         lists[index] = lists[index].next;
    //     return result;
    // }
}