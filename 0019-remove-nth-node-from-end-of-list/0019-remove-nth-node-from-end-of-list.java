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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        if(head == null || head.next == null){
            return null;
        }
        int len = 0;
        ListNode curr = head;
        while(curr != null){
            curr = curr.next;
            len++;
        }
        int cnt = len - n;
        if(n == len){
            return head.next;
        }
        ListNode prev = null;
        curr = head;
        
        while(cnt > 0){
            prev = curr;
            curr = curr.next;
            cnt--;
        }
        prev.next = curr.next;
        return head;
    }
}