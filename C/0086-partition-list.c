/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* partition(struct ListNode* head, int x) {
    struct ListNode* left;
    left=(struct ListNode*)malloc(sizeof(struct ListNode));
    left->val=-1;
    struct ListNode* leftnew=left;
    struct ListNode* right;
    right=(struct ListNode*)malloc(sizeof(struct ListNode));
    right->val=-1;
    struct ListNode* rightnew=right;
    struct ListNode* temp=head;
    while(temp!=NULL){
        if(temp->val<x)
        {
            left->next=temp;
            left=temp;
            temp=temp->next;
        }
        else
        {
            right->next=temp;
            right=temp;
            temp=temp->next;
        }
    }
    right->next=NULL;
    left->next=rightnew->next;
    free(rightnew);
    head=leftnew->next;
    free(leftnew);
    return head;

}