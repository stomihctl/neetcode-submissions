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

        ListNode l = head;
        ListNode lprev = null;
        ListNode r = head;
        while(n > 0){
            r = r.next;
            n--;
        }
        while(r != null){
            r = r.next;
            lprev = l;
            l = l.next;
        }
        if(lprev == null){
            head = l.next;
        }
        else{
            lprev.next = l.next;
        }
        return head;
    }
}
