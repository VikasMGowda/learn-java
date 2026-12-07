public class MainQueueLL
{
    public static void main(String[] args)
    {
        QueueLL queue = new QueueLL();

        System.out.println("----------");
        System.out.println("Initially");
        System.out.println("----------");

        queue.display();

        System.out.println();

        System.out.println("Is Empty : " + queue.isEmpty());

        // Enqueue
        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);
        queue.enqueue(40);
        queue.enqueue(50);

        System.out.println();

        queue.display();

        System.out.println("Front element: " + queue.peek());

        System.out.println();

        System.out.println("------------");
        System.out.println("Dequeue");
        System.out.println("------------");

        System.out.println("Deleted: " + queue.dequeue());
        System.out.println("Deleted: " + queue.dequeue());

        System.out.println("\nAfter Dequeue:");

        queue.display();

        System.out.println("\nFront element: " + queue.peek());

        System.out.println("Is Empty: " + queue.isEmpty());
    }
}
