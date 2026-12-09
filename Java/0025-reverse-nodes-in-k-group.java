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
    public ListNode getKthNode(ListNode current,int k)
    {
        while(current!=null && k>1)
        {
            current=current.next;
            k--;
        }
        return current;
    }

    public ListNode reverse(ListNode head)
    {
        ListNode prev=null;
        ListNode temp=head;
        while(temp!=null)
        {
            ListNode front=temp.next;
            temp.next=prev;
            prev=temp;
            temp=front;
        }
        return prev;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        if(head==null||k<=1)return head;
        ListNode temp=head;
        ListNode prev=null;
        while(temp!=null)
        {
            ListNode kthNode=getKthNode(temp,k);
            if(kthNode==null)
            {
                if(prev!=null)
                prev.next=temp;
                break;
            }
            ListNode nextNode=kthNode.next;
            kthNode.next=null;
            reverse(temp);
            if(temp==head)
            {
                head=kthNode;
            }
            else
            {
                prev.next=kthNode;
            }
            prev=temp;
            temp=nextNode;
        }
       return head;
    }
}