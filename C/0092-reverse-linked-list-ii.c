/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     struct ListNode *next;
 * };
 */
struct ListNode* reverse(struct ListNode* head){
    struct ListNode* curr = head;
    struct ListNode* prev = NULL;

    while(curr != NULL){
        struct ListNode* front = curr->next;
        curr->next = prev;
        prev = curr;
        curr = front;
    }
    return prev;
}
struct ListNode* reverseBetween(struct ListNode* head, int left, int right) {

    if(head == NULL || left == right)
        return head;

    struct ListNode *dummy = (struct ListNode *)malloc(sizeof(struct ListNode));
    dummy->next = head;

    struct ListNode *prev = dummy;

    for(int i=1;i<left;i++)
        prev = prev->next;

    struct ListNode *start = prev->next;
    struct ListNode *end = start;

    for(int i=left;i<right;i++)
        end = end->next;

    struct ListNode *last = end->next;
    end->next = NULL;

    prev->next = reverse(start);
    start->next = last;

    return dummy->next;
}