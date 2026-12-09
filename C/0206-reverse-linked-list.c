/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* reverseList(struct ListNode* head) {
    if(head==NULL || head->next == NULL) return head;
    struct ListNode* prev=NULL;
    struct ListNode* front;
    struct ListNode* temp=head;
    while(temp!=NULL)
    {
        front=temp->next;
        temp->next=prev;
        prev=temp;
        temp=front;

    }
    return prev;
    
}