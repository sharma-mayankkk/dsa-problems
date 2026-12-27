package STRIVERaTOz.StackAndQueue.Implementation;

public class QueueUsingLL {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node front;
    private Node rear;

    public QueueUsingLL() {
        front = null;
        rear = null;
    }

    //Enqueue
    public void enqueue(int data){
        Node newNode = new Node(data);

        if (isEmpty()){
            front = rear = newNode;
            return;
        }

        rear.next = newNode;
        rear = newNode;
    }

    //dequeue
    public int dequeue(){
        if (isEmpty()){
            return -1;
        }

        int removed = front.data;
        front = front.next;

        if (front == null) {
            rear = null;
        }

        return removed;
    }

    //top
    public int top(){
        if(isEmpty()){
            return -1;
        }
        return front.data;
    }

    //check Empty
    public boolean isEmpty() {
        return front == null;
    }
}
