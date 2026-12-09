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
    public int findCount(ListNode head)
    {
        int count =0;
        ListNode temp=head;
        while(temp!=null)
        {
            count++;
                temp=temp.next;
        }
        return count;
    }
    public int getDecimalValue(ListNode head) {
        ListNode temp=head;
      int count=findCount(head)-1;
        int sum=0;
        while(temp!=null && count>=0)
        {
            sum+=temp.val*Math.pow(2,count);
            count--;
            temp=temp.next;
        }
        return sum;
    }
}