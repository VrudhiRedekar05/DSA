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
    public ListNode rotateRight(ListNode head, int k) {
        if(head == null){
            return null;
        }
        int len = 0;
        ListNode temp = head;
        while(temp != null){
            temp = temp.next;
            len++;
        }

        k = k % len;
        if(k == 0){
            return head;
        }
        ListNode originalHead = head;
        temp = head;
        ListNode fut = head.next;
        int target = len-k-1;
        while(target > 0 && temp.next != null){
            temp = fut;
            fut = fut.next;
            target--;
        }
        temp.next = null;
        ListNode newHead = fut;
        ListNode curr = fut;
        while(curr.next != null){
            curr = curr.next;
        }
        curr.next = originalHead;
        return newHead;
    }
}