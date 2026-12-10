import java.util.ArrayList;

public class QueueArrayList
{
    ArrayList<Integer> queue = new ArrayList<>();

    // Constructor
    public QueueArrayList()
    {
        queue = new ArrayList<>();
    }

    // Check empty
    public boolean isEmpty()
    {
        return queue.isEmpty();
    }

    // Enqueue
    public void enqueue(int value)
    {
        queue.add(value);
        System.out.println(value + " inserted");
    }

    // Dequeue
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue.remove(0);
    }

    // Peek
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return -1;
        }

        return queue.get(0);
    }

    // Size
    public int size()
    {
        return queue.size();
    }

    // Display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return;
        }

        for(int i = 0; i < queue.size(); i++)
        {
            System.out.print(queue.get(i) + " ");
        }

        System.out.println();
    }

    public static void main(String[] args)
    {
        QueueArrayList q = new QueueArrayList();

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        q.display();

        System.out.println("Front: " + q.peek());

        System.out.println("Removed: " + q.dequeue());

        q.display();

        System.out.println("Size: " + q.size());
    }
}
