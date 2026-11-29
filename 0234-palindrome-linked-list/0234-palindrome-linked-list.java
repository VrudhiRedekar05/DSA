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
    public boolean isPalindrome(ListNode head) {
        int len = 0;
        ListNode curr = head;
        List<Integer> list = new ArrayList<>();
        while(curr != null){
            list.add(curr.val);
            curr = curr.next;
            len++;
        }
        int left = 0, right = len-1;
        while(left <= right){
            if(list.get(left) != list.get(right)){
                return false;
            }
            left++;
            right--;
        }
        
        return true;
    }
}