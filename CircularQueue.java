  //Approach 1 :
    //1.one array location is always left empty --sacrifice
    //Bcoz : avoid amibiguity of empty or full
    //2.front points to empty location before the first element (front =0)
    //3.rear points to the last inserted element
    //empty condition : front == rear
    //full condition : (rear +1) % size == front
    //Bcoz one location is always empty, an array of size N can store only N-1 elements
    //Time complexity : enqeue --O(1), Dequeue == O(1)
    //space comlexity : O(n)

public class CircularQueue
{
    int size;
    int front;
    int rear;
    int[] queue;

    //constructor - creates a circular queue
    //initially : front =0, rear =0

    public CircularQueue(int size)
    {
        this.size = size;
        queue = new int[size];
        front = 0;
        rear = 0;
    }

    //check if the queue is full
    //Queue becomes full when nxt position of rear becomes front

    public boolean isFull()
    {
        return (rear + 1) % size == front;
    }

    //check if empty
    //queue is when rear == front
    public boolean  isEmpty()
    {
        return front == rear;
    }

    //insert elements --enqueue
    //steps :
    //1.check if queue is full
    //2.move rear one step
    //3.insert element

    public void enqueue(int value)
    {
        if(isFull())
        {
            System.out.println("Queue is full");
            return;
        }

        rear = (rear + 1) % size;

        queue[rear] = value;
    }

    //Remove element --dequeue
    //steps:
    //1.check is empty
    //2.move front one step
    //3.return removed element

    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return  - 1;
        }

        front = (front + 1) % size;
        return queue[front];
    }

    //return front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is Empty");
            return  - 1;
        }
        
        return queue[(front + 1)% size];
    }

    //display
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        int i = (front + 1) % size;

        do
        {
            System.out.println(queue[i]+" ");

            i = (i + 1) % size;
        }
        while (i != (rear + 1) % size);

        System.out.println();
    }

}
