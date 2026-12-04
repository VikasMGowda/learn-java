public class MainCircularQueue
{
    public static void main(String[] args)
    {
        CircularQueue q = new CircularQueue(7);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);

        System.out.println();

        q.display();

        System.out.println();

        System.out.println("Deleted : " + q.dequeue());
        System.out.println("Deleted : " + q.dequeue());

        System.out.println();

        q.display();

        System.out.println();

        q.enqueue(70);
        q.enqueue(80);

        q.display();
        
    }
}
