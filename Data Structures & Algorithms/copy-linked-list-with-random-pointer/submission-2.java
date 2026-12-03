/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        Map<Node, List<Node>> map = new HashMap<>();

        Node h = head;

        Node newhead = null;
        Node curr = null;

        while(h != null){
            if(newhead == null){
                newhead = new Node(h.val);
                curr = newhead;
            }
            else{
                Node tmp = new Node(h.val);
                curr.next = tmp;
                curr = tmp;
            }
            if(h.random != null){
                if(map.get(h.random) == null){
                    map.put(h.random, new ArrayList<>());
                }
                map.get(h.random).add(curr);
            }  
            h = h.next;                        
        }
        h = head;
        curr = newhead;
        while(h != null){
            if(map.get(h) != null){
                while(map.get(h).size() > 0){
                    Node tmp = map.get(h).remove(map.get(h).size() - 1);
                    tmp.random = curr;
                }
            }
            h = h.next;
            curr = curr.next;
        }
        return newhead;
    }
}
