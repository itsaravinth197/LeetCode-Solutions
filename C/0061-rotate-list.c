/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
 struct ListNode* getKthNode(struct ListNode* head,int k)
 {
    k=k-1;
    struct ListNode* temp=head;
    while(temp!=NULL && k>0)
    {
        k--;
        temp=temp->next;
    }
    return temp;
 }
struct ListNode* rotateRight(struct ListNode* head, int k) {
    struct ListNode* temp=head;
    int length=1;
    if(head==NULL)return head;
    while(temp->next!=NULL)
    {
        length+=1;
        temp=temp->next;
    }
    if(k%length==0) return head;
    k=k%length;
    temp->next=head;
    
    struct ListNode* newTail=getKthNode(head,length-k);
    head=newTail->next;
    newTail->next=NULL;
    return head;
}