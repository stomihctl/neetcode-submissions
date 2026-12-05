class Node{
    public int key;
    public int val;

    public Node(int key, int val){
        this.key = key;
        this.val = val;
    }

    public Node next;
    public Node prev;
}

class LRUCache {
    private int cap;
    Node head;
    Node tail;
    private int cnt;
    Map<Integer, Node> map = new HashMap<>();

    private void add(Node tmp){
        if(tmp == tail){
            return;
        }
        if(head != tmp){
            tmp.prev.next = tmp.next;
        }
        else{
            head = tmp.next;
        }
        tmp.next.prev = tmp.prev;
        tail.next = tmp;
        tmp.prev = tail;
        tmp.next = null;
        tail = tmp;
    }

    public LRUCache(int capacity) {
        cap = capacity;
        head = null;
        tail = null;
        cnt = 0;
    }
    
    public int get(int key) {
        if(!map.containsKey(key)){
            return -1;
        }
        Node tmp = map.get(key);
        add(tmp);
        return tmp.val;
    }
    
    public void put(int key, int value) {
        Node tmp;
        if(map.containsKey(key)){
            tmp = map.get(key);
            tmp.val = value;
            add(tmp);
        }
        else{
            tmp = new Node(key, value);
            if(tail == null){
                head = tmp;
                tail = tmp;
            }
            else{
                tail.next = tmp;
                tmp.prev = tail;
                tail = tmp;
            }
            if(cnt == cap){
                map.remove(head.key);
                head = head.next;
                head.prev.next = null;
                head.prev = null;

            }
            else{
                cnt++;
            }
            map.put(key, tmp);
        }

    }
}
