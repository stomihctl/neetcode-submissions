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
            if(h.random == null){
                curr.next = null;
            }
            /*else if(map.get(h) != null){
                curr.random = map.get(h);
            }*/
            else{
                if(map.get(h.random) == null){
                    map.put(h.random, new ArrayList<>());
                }
                map.get(h.random).add(curr);
            }  
            h = h.next;                        
        }
        h = head;
        curr = newhead;
        /*for(Map.Entry<Node, Node> e : map.entrySet()){
            System.out.println(e.getKey().val + " " + e.getValue().val);
        }*/
        while(h != null){
            if(map.get(h) != null){
                while(map.get(h).size() > 0){
                    Node tmp = map.get(h).remove(0);
                    tmp.random = curr;
                }
            }
            h = h.next;
            curr = curr.next;
        }
        return newhead;
    }
}
