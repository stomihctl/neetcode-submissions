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
    private ListNode reverse(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        ListNode next = head.next;
        while(next != null){
            curr.next = prev;
            prev = curr;
            curr = next;
            next = next.next;
        }
        curr.next = prev;
        return curr;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode startprev = null;
        ListNode start = head;
        ListNode endprev = null;
        ListNode end = head;
        int cnt = 0;
        while(end != null || cnt == k){
            if(end != null){
                endprev = end;
                end = end.next;
                cnt++;
            }
            if(cnt == k){
                //System.out.println(endprev.val + " " + start.val);
                endprev.next = null;
                ListNode tmp = reverse(start);
                if(start == head){
                    head = endprev;
                    //System.out.println(head.val);
                    //System.out.println(head.next.val);
                }
                else{
                    startprev.next = endprev;
                }
                start.next = end;
                startprev = start;
                start = end;
                cnt = 0;
            }
        }

        return head;        
    }
}
