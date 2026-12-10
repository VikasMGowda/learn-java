import java.util.ArrayList;

public class QueueArrayList
{
    public static void main(String[] args)
    {
        ArrayList<Integer> enqueuelist = new ArrayList<>();

        // Enqueue
        enqueuelist.add(10);
        enqueuelist.add(20);
        enqueuelist.add(30);
        enqueuelist.add(40);

        System.out.println("Queue: " + enqueuelist);

        // Peek
        System.out.println("Front element: " + enqueuelist.get(0));

        // Dequeue
        int removed = enqueuelist.remove(0);

        System.out.println("Removed element: " + removed);

        // Display
        System.out.println("Queue after dequeue: " + enqueuelist);

        // isEmpty
        System.out.println("Is Empty: " + enqueuelist.isEmpty());

        // Size
        System.out.println("Queue Size: " + enqueuelist.size());
    }
}
