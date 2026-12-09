import java.util.LinkedList;
import java.util.Queue;

class RecentCounter {
    private final Queue<Integer> queue;

    public RecentCounter() {
        this.queue = new LinkedList<>();
    }
    
    public int ping(int t) {
        this.queue.add(t);
        while (!this.queue.isEmpty() && this.queue.peek() < t - 3000) {
            this.queue.poll();
        }
        return this.queue.size();
    }
}