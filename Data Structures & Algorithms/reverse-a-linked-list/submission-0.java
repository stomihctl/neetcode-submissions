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
        if(head == null){
            return head;
        }
        ListNode left = head;
        ListNode right = head.next;
        left.next = null;
        ListNode tmp = null;
        while(right != null){
            tmp = right.next;
            right.next = left;
            left = right;
            right = tmp;
        }
        return left;
    }
}
