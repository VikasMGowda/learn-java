import java.util.Deque;

public class DequeueDemo
{
    void main() {
        DemoDequeue();
    }

    public static void DemoDequeue()
    {
        Deque<Integer> myqueue= new Deque<Integer>();

        //Insertion

        myqueue.push(1);

        myqueue.offer(2);
        myqueue.offerFirst(3);
        myqueue.offerLast(4);

        myqueue.add(5);
        myqueue.addFirst(6);
        myqueue.addLast(7);
        
    }
}
