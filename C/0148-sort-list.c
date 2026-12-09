/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
 struct ListNode* middle(struct ListNode* head)
 {
    struct ListNode* slow=head;
    struct ListNode* fast=head->next->next;
    while(fast!=NULL&&fast->next!=NULL)
    {
        slow=slow->next;
        fast=fast->next->next;
    }
    return slow;
 }
 struct ListNode* mergeTwoList(struct ListNode* list1,struct ListNode* list2)
 {
    struct ListNode* dummyNode;
    dummyNode=(struct ListNode*)malloc(sizeof(struct ListNode));
    dummyNode->val=0;
    struct ListNode* temp=dummyNode;
    while(list1!=NULL&&list2!=NULL)
    {
        if(list1->val<=list2->val)
        {
            temp->next=list1;
            temp=list1;
            list1=list1->next;
        }
        else
        {
            temp->next=list2;
            temp=list2;
            list2=list2->next;
        }
    }
    if(list1!=NULL)temp->next=list1;
    else temp->next=list2;

    return dummyNode->next;
 }


struct ListNode* sortList(struct ListNode* head) {
    if(head==NULL||head->next==NULL)return head;
    struct ListNode* mid=middle(head);
    struct ListNode* right=mid->next;
    mid->next=NULL;
    struct ListNode* left=head;

    left=sortList(left);
    right=sortList(right);
    return mergeTwoList(left,right);
    
}