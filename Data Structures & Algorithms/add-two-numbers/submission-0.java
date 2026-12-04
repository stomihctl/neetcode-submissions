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

        int cnt1 = 0;
        int cnt2 = 0;
        ListNode head = l1;
        while(head != null){
            head = head.next;
            cnt1++;
        }
        head = l2;
        while(head != null){
            head = head.next;
            cnt2++;
        }
        if(cnt1 >= cnt2){
            head = l1;
        }
        else{
            head = l2;
            l2 = l1;
            l1 = head;
        }
        int rest = 0;
        ListNode l1prev = null;
        while(l1 != null){
            if(l2 != null){
                int resttmp = (l1.val + l2.val + rest) / 10;
                l1.val = (l1.val + l2.val + rest) % 10;
                rest = resttmp;
                l2 = l2.next;
            }
            else{
                int resttmp = (l1.val + rest) / 10;
                l1.val = (l1.val + rest) % 10;
                rest = resttmp;
            }
            l1prev = l1;
            l1 = l1.next;
        }
        if(rest > 0){
            ListNode newNode = new ListNode(rest);
            l1prev.next = newNode;
        }
        return head;
    }
}
