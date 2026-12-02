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
    public ListNode recursive(ListNode l, ListNode r){
        if(r.next != null){
            l = recursive(l, r.next);
        }
        if(l == null){
            return null;
        }
        if(l == r || r.next == l){
            l.next = null;
            return null;
        }
        r.next = l.next;
        l.next = r;
        return r.next;
    }
    public void reorderList(ListNode head) {
        if(head == null || head.next == null || head.next.next == null){
            return;
        }
        ListNode l = head;
        ListNode r = head.next;
        recursive(l, r);
    }
}
