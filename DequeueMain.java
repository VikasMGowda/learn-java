
public class DequeueMain
{
    public static void main(String[] args)
    {
        DequeueArray dq = new DequeueArray(5);

        dq.insertRear(10);
        dq.insertRear(20);
        dq.insertRear(30);

        dq.insertFront(5);
        dq.insertFront(1);

        dq.display();

        dq.deleteFront();
        dq.deleteRear();

        dq.display();

        System.out.println("Front: " + dq.getFront());
        dq.display();
        
        System.out.println();

        System.out.println("Rear: " + dq.getRear());
        dq.display();
    }
}
