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
    public ListNode mergeKLists(ListNode[] lists) {
        if(lists.length == 0){
            return null;
        }
        if(lists.length == 1){
            return lists[0];
        }
        ListNode head = null;
        ListNode currprev = null;
        ListNode curr = null;
        ListNode currnext = null;
        for(int i = 0; i < lists.length; i++){
            if(lists[i] == null){
                continue;
            }
            if(head == null){
                head = lists[i];
                curr = head;
                currnext = curr.next;
                continue;
            }
            ListNode tmp = lists[i];
            ListNode tmpnext = tmp.next;
            while(currnext != null && tmp != null){
                if(curr.val <= tmp.val){
                    if(tmp.val < currnext.val){
                        curr.next = tmp;
                        tmp.next = currnext;
                        currprev = curr;
                        curr = tmp;
                        tmp = tmpnext;
                        if(tmpnext != null){
                            tmpnext = tmpnext.next;
                        }
                    }
                    else{
                        currprev = curr;
                        curr = currnext;
                        currnext = currnext.next;
                    }
                }
                else if(head == curr){
                    tmp.next = curr;
                    head = tmp;
                    currprev = tmp;
                    tmp = tmpnext;
                    if(tmpnext != null){
                        tmpnext = tmpnext.next;
                    }
                }
                else{
                    currprev.next = tmp;
                    tmp.next = curr;
                    currprev = tmp;
                    tmp = tmpnext;
                    if(tmpnext != null){
                        tmpnext = tmpnext.next;
                    }
                }
            }
            if(tmp != null){
                if(curr.val <= tmp.val){
                    curr.next = tmp;
                }
                else if(curr == head){
                    head = tmp;
                    while(tmp.next != null){
                        tmp = tmp.next;
                    }
                    tmp.next = curr;
                }
                else{
                    currprev.next = tmp;
                    while(tmp.next == null){
                        tmp = tmp.next;
                    }
                    tmp.next = curr;
                }
            }
            curr = head;
            currprev = null;
            currnext = curr.next;        
            
        }

        return head;

    }
}
