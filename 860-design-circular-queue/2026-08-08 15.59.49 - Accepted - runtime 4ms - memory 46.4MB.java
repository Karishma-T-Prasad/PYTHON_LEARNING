class MyCircularQueue {
    private final int[] queue;
    private int front;
    private int rear;
    private int count;
    private final int size;
    public MyCircularQueue(int k) {
        this.size = k;
        this.queue = new int[k];
        this.front = 0;
        this.rear = -1;
        this.count = 0;
    }
    public boolean enQueue(int value) {
        if (this.isFull()) {
            return false;
        }
        this.rear = (this.rear + 1) % this.size;
        this.queue[this.rear] = value;
        this.count++;
        return true;
    }
    public boolean deQueue() {
        if (this.isEmpty()) {
            return false;
        }
        this.front = (this.front + 1) % this.size;
        this.count--;
        return true;
    }
    public int Front() {
        if (this.isEmpty()) {
            return -1;
        }
        return this.queue[this.front];
    }
    public int Rear() {
        if (this.isEmpty()) {
            return -1;
        }
        return this.queue[this.rear];
    }
    public boolean isEmpty() {
        return this.count == 0;
    }
    public boolean isFull() {
        return this.count == this.size;
    }
}