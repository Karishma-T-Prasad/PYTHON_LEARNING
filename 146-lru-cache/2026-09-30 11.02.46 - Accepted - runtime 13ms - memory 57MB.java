class LRUCache {
    private int capacity;
    private int size;
    private int head;
    private int tail;
    private int[] values;
    private int[] next;
    private int[] prev;

    public LRUCache(int capacity) {
        this.capacity = capacity;
        this.size = 0;
        this.values = new int[10001];
        this.next = new int[10001];
        this.prev = new int[10001];
        java.util.Arrays.fill(values, -1);
        this.head = -1;
        this.tail = -1;
    }
    
    public int get(int key) {
        if (values[key] == -1) {
            return -1;
        }
        moveToHead(key);
        return values[key];
    }
    
    public void put(int key, int value) {
        if (values[key] != -1) {
            values[key] = value;
            moveToHead(key);
            return;
        }
        if (size == capacity) {
            int lru = tail;
            removeNode(lru);
            values[lru] = -1;
            size--;
        }
        values[key] = value;
        addFirst(key);
        size++;
    }

    private void moveToHead(int key) {
        if (key == head) return;
        removeNode(key);
        addFirst(key);
    }

    private void removeNode(int key) {
        if (key == head) {
            head = next[key];
        }
        if (key == tail) {
            tail = prev[key];
        }
        if (prev[key] != -1) {
            next[prev[key]] = next[key];
        }
        if (next[key] != -1) {
            prev[next[key]] = prev[key];
        }
        prev[key] = -1;
        next[key] = -1;
    }

    private void addFirst(int key) {
        if (head == -1) {
            head = key;
            tail = key;
            prev[key] = -1;
            next[key] = -1;
        } else {
            next[key] = head;
            prev[head] = key;
            prev[key] = -1;
            head = key;
        }
    }
}