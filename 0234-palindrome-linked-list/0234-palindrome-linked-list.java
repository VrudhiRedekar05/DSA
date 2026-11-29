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
    public ListNode reverseList(ListNode head) {

    ListNode prev = null;
    ListNode curr = head;

    while(curr != null) {

        ListNode nextNode = curr.next; // Save next node

        curr.next = prev;          // Reverse the link

        prev = curr;               // Move prev forward
        curr = nextNode;           // Move curr forward
    }

    return prev;
}
    public boolean isPalindrome(ListNode head) {
        if(head == null || head.next == null)
            return true;
        int len = 0;
        ListNode curr = head;
        ListNode prev = null;
        while(curr != null){
            curr = curr.next;
            len++;
        }
        len = len/2;
        curr = head;
        while(len > 0){
            prev = curr;
            curr = curr.next;
            len--;
        }
        prev.next = null;
        ListNode head1 = head;
        ListNode head2 = reverseList(curr);
        
        while(head1 != null){
            if(head1.val != head2.val){
                return false;
            }
            head1 = head1.next;
            head2 = head2.next;
        }
        
        return true;
    }
}