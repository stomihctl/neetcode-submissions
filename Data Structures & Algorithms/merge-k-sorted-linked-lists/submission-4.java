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
    private ListNode mergeTwoLists(ListNode list1, ListNode list2){
        if(list1 == null){
            return list2;
        }
        if(list2 == null){
            return list1;
        }

        ListNode head = null;
        ListNode headnext = null;

        while(list1 != null && list2 != null){
            if(list1.val <= list2.val){
                if(head == null){
                    head = list1;
                }
                else{
                    headnext.next = list1;
                } 
                headnext = list1;
                list1 = list1.next;                
            }
            else{
                if(head == null){
                    head = list2;
                }
                else{
                    headnext.next = list2;
                } 
                headnext = list2;
                list2 = list2.next;                
            }
        }
        if(list1 != null){
            headnext.next = list1;
        }
        else{
            headnext.next = list2;
        }
        return head;
    }
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0){
            return null;
        }
        if(lists.length == 1){
            return lists[0];
        }
        int cnt = 0;
        int len = lists.length;
        while(len != 1){
            for(int i = 0; i < len; i = i + 2){
                lists[cnt++] = mergeTwoLists(lists[i], i != len - 1 ? lists[i + 1] : null);
            }
            len = cnt;
            cnt = 0;
        }
        return lists[0];
    }
}
