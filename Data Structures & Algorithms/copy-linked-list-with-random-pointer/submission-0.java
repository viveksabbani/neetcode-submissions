/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head==null)
            return head;
        Node cur = head;
        while(cur!=null){
            Node tmp = cur.next;
            cur.next = new Node(cur.val);
            cur.next.next = tmp;
            cur = tmp;
        }
        cur = head;
        while(cur!=null){
            cur.next.random = cur.random!=null?cur.random.next:null;
            cur = cur.next.next;
        }
        Node ptr1 = head;
        Node result = head.next;
        Node ptr2 = head.next;
        while(ptr2.next!=null){
            ptr1.next = ptr1.next.next;
            ptr2.next = ptr2.next.next;
            ptr1 = ptr1.next;
            ptr2 = ptr2.next;
        }
        ptr1.next = ptr1.next.next;
        return result;

    }
}
