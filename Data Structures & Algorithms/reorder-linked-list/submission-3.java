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
    public void reorderList(ListNode head) {
        if(head == null || head.next == null || head.next.next == null){
            return;
        }
        ListNode slow = head;
        ListNode fast = head.next.next;

        while(fast != null){
            fast = fast.next;
            if(fast != null){
                fast = fast.next;
            }
            slow = slow.next;
        }

        //System.out.println(slow.val);
        ListNode rhead = slow.next;
        slow.next = null;
        ListNode rprev = null;

        while(rhead.next != null){
            ListNode tmp = rhead.next;
            rhead.next = rprev;
            rprev = rhead;
            rhead = tmp;
        }
        rhead.next = rprev;

        /*while(rhead != null){
            System.out.println(rhead.val);
            rhead = rhead.next;
        }
        System.out.println("dsadasds");
        while(head != null){
            System.out.println(head.val);
            head = head.next;
        }*/
        ListNode lhead = head;
        while(rhead != null){
            ListNode tmpl = lhead.next;
            ListNode tmpr = rhead.next;
            lhead.next = rhead;
            rhead.next = tmpl;
            lhead = tmpl;
            rhead = tmpr;
        }
    }
}
