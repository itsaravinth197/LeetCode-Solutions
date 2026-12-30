/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* mergeTwoLists(struct ListNode* list1, struct ListNode* list2) {
    if(list1==NULL &&list2==NULL) return NULL;
    struct ListNode* temp1=list1;
    struct ListNode* temp2=list2;
    struct ListNode* dummyNode;
    dummyNode=(struct ListNode*)malloc(sizeof(struct ListNode));
    dummyNode->val=0;
    struct ListNode* ptr=dummyNode;
    while(temp1!=NULL && temp2!=NULL)
    {
       if(temp1->val<=temp2->val)
       {
          ptr->next=temp1;
          temp1=temp1->next;
          
       }
       else
       {
        ptr->next=temp2;
        temp2=temp2->next;
        
       }
       ptr=ptr->next;
    }
    if(temp1!=NULL) ptr->next=temp1;
    if(temp2!=NULL) ptr->next=temp2;
    return dummyNode->next;
    
}