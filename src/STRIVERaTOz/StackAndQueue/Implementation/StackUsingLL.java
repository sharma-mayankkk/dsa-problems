package STRIVERaTOz.StackAndQueue.Implementation;

public class StackUsingLL {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node top;

    public StackUsingLL() {
        top = null;
    }

    //Insert Element;
    public void push(int data) {
        Node newNode = new Node(data);
        newNode.next = top;

        top = newNode;
    }

    //pop element;
    public int pop() {
        if (isEmpty()) {
            System.out.println("Stack UnderFlow");
            return -1;
        }

        int removed = top.data;
        top = top.next;

        return removed;
    }

    //peek Element:
    public int peek() {
        if (isEmpty()) {
            System.out.println("Stack UnderFlow");
            return -1;
        }
        return top.data;
    }

    //check is it empty or not

    public boolean isEmpty() {
        return top == null;
    }
}
