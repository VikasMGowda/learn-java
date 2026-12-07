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

        queue.enqeue(10);
        queue.enqeue(20);
        queue.enqeue(30);
        queue.enqeue(40);
        queue.enqeue(50);

        System.out.println();

        queue.display();

        System.out.println("front element "+ queue.peek());

        System.out.println();

        queue.display();

        System.out.println("------------");

        System.out.println("dequeue ");

        System.out.println(queue.dequeue());
        System.out.println(queue.dequeue());
        


    }
}
