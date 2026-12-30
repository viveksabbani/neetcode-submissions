class LRUCache {
    class Node{
        Node prev,next;
        int key,val;
        public Node(int key,int val){
            this.key = key;
            this.val = val;
            this.prev = null;
            this.next = null;
        }

        public Node(){
            this.key = this.val = 0;
            this.prev = this.next = null;
        }
    }
    int capacity;
    int count;
    Node head,tail;
    Map<Integer,Node> map = new HashMap();
    public LRUCache(int capacity) {
        this.capacity = capacity;
        head = new Node();
        tail = new Node();
        head.next = tail;
        tail.prev = head;
        count = 0; 
    }

    public void addNode(Node node){
        node.prev = head;
        node.next = head.next;
        head.next.prev = node;
        head.next = node;
    }
    public void removeNode(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }
    public void moveNode(Node node){
        removeNode(node);
        addNode(node);
    }
    public void popTail(){
        Node poppedNode = tail.prev;
        tail.prev = poppedNode.prev;
        tail.prev.next = tail;
        map.remove(poppedNode.key);
    }
    public int get(int key) {
        Node result = map.get(key);
        if(result==null)
            return -1;
        else{
            this.moveNode(result);
            return result.val;
        }
    }
    
    public void put(int key, int value) {
        Node result = map.get(key);
        if(result==null){
            result = new Node(key,value);
            addNode(result);
            map.put(key,result);
            count++;
            if(count>capacity){
                popTail();
                count--;
            }
        }else{
            moveNode(result);
            result.val = value;
        }
    }
}