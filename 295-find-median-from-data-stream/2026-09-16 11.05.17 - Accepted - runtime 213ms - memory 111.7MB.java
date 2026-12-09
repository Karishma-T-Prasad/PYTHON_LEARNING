import java.util.*;
class MedianFinder {
    private PriorityQueue<Integer> la = new PriorityQueue<>();
    private PriorityQueue<Integer> sm = new PriorityQueue<>(Collections.reverseOrder());

    public MedianFinder() {}

    public void addNum(int num) {
        sm.offer(num);
        la.offer(sm.poll());
        if (sm.size() < la.size()) sm.offer(la.poll());
    }

    public double findMedian() {
        return sm.size() > la.size() ? sm.peek() : (sm.peek() + la.peek()) / 2.0;
    }
}