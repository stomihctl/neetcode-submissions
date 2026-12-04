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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        ListNode head = l1;
        ListNode head1 = l1;
        ListNode head2 = l2;

        int rest = 0;
        ListNode l1prev = null;
        ListNode l2prev = null;
        while(l1 != null || l2 != null){
            if(l2 == null){
                l2prev = null;
                int resttmp = (l1.val + rest) / 10;
                l1.val = (l1.val + rest) % 10;
                rest = resttmp;
                l1prev = l1;
                l1 = l1.next;
            }
            else if(l1 == null){
                l1prev = null;
                head = head2;
                int resttmp = (l2.val + rest) / 10;
                l2.val = (l2.val + rest) % 10;
                rest = resttmp;
                l2prev = l2;
                l2 = l2.next;
            }
            else{
                int resttmp = (l1.val + l2.val + rest) / 10;
                int l1valprev = l1.val;
                l1.val = (l1.val + l2.val + rest) % 10;
                l2.val = (l1valprev + l2.val + rest) % 10;
                rest = resttmp;
                l1prev = l1;
                l2prev = l2;
                l2 = l2.next;
                l1 = l1.next;
            }
            
        }
        if(rest > 0){
            System.out.println(rest);
            ListNode newNode = new ListNode(rest);
            if(l1prev != null){
                l1prev.next = newNode;
            }
            else{
                l2prev.next = newNode;
            }
        }
        return head;
    }
}
