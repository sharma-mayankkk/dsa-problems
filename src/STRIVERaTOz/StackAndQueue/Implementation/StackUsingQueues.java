package STRIVERaTOz.StackAndQueue.Implementation;

import java.util.LinkedList;
import java.util.Queue;

public class StackUsingQueues {
    private Queue<Integer> q1 = new LinkedList<>();
    private Queue<Integer> q2 = new LinkedList<>();

    //push data:
    public void push(int data) {
        while (!q1.isEmpty()) {
            q2.add(q1.remove());
        }

        q1.add(data);

        while (!q2.isEmpty()) {
            q1.add(q2.remove());
        }
    }

    //pop
    public int pop() {
        if (q1.isEmpty()) return -1;
        return q1.remove();
    }

    //top
    public int top() {
        if (q1.isEmpty()) return -1;
        return q1.peek();
    }

    //empty
    public boolean isEmpty() {
        return q1.isEmpty();
    }
}
