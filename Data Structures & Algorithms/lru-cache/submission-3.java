class ListNode{
    private int key;
    private int val;

    public ListNode(int key, int val){
        this.key = key;
        this.val = val;
    }

    public ListNode next;
    public ListNode prev;
}

class LRUCache {
    private int cap;
    ListNode head;
    ListNode tail;
    private int cnt;
    Map<Integer, ListNode> map = new HashMap<>();

    private void add(ListNode tmp){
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
        ListNode tmp = map.get(key);
        add(tmp);
        return tmp.val;
    }
    
    public void put(int key, int value) {
        ListNode tmp;
        if(map.containsKey(key)){
            tmp = map.get(key);
            tmp.val = value;
            add(tmp);
        }
        else{
            tmp = new ListNode(key, value);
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
