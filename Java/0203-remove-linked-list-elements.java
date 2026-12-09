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
    public ListNode removeElements(ListNode head, int val) {
        ListNode dummyNode=new ListNode(0);
        dummyNode.next=head;
        ListNode temp=dummyNode;
        while(temp.next!=null)
        {
            if(temp.next.val==val)temp.next=temp.next.next;
            else temp=temp.next;
        }
        return dummyNode.next;
    }
}