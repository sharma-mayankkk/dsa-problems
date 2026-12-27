package STRIVERaTOz.StackAndQueue.Implementation;

import java.util.Stack;

public class QueueUsingStacks {
    Stack<Integer> s1 = new Stack<>();
    Stack<Integer> s2 = new Stack<>();

    public void enqueue(int data) {
        while (!s1.isEmpty()) {
            s2.push(s1.pop());
        }

        s1.push(data);

        while (!s2.isEmpty()) {
            s1.push(s2.pop());
        }
    }

    public int dequeue() {
        if (s1.isEmpty()) return -1;
        return s1.pop();
    }

    public int peek() {
        if (s1.isEmpty()) return -1;
        return s1.peek();
    }

    public boolean isEmpty() {
        return s1.isEmpty();
    }
}
