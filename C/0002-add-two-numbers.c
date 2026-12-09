/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* addTwoNumbers(struct ListNode* l1, struct ListNode* l2) {
    struct ListNode* dummyNode;
    dummyNode=(struct ListNode*)malloc(sizeof(struct ListNode));
    dummyNode->val=0;
    struct ListNode* temp=dummyNode;
    struct ListNode* ptr1=l1;
    struct ListNode* ptr2=l2;
   
    int carry=0;
    while(ptr1!=NULL || ptr2!=NULL)
    {
        int sum=carry;
        if(ptr1!=NULL)sum=sum+ptr1->val;
        if(ptr2!=NULL)sum=sum+ptr2->val;
        carry=sum/10;
        sum=sum%10;
        struct ListNode* s;
        s=(struct ListNode*)malloc(sizeof(struct ListNode));
        s->val=sum;
        s->next=NULL;

        temp->next=s;
        temp=temp->next;

        if(ptr1)ptr1=ptr1->next;
        if(ptr2)ptr2=ptr2->next;
        
    }
    if(carry!=0)
    {
        struct ListNode* newNode;
        newNode=(struct ListNode*)malloc(sizeof(struct ListNode));
        newNode->val=carry;
        newNode->next=NULL;

        temp->next=newNode;
    }
    return dummyNode->next;
}