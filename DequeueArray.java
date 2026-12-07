public class DequeueArray
{
    // Step 1: Declare variables
    int front;
    int rear;
    int size;
    int[] dequeue;

    // Step 2: Constructor
    public DequeueArray(int size)
    {
        this.size = size;
        dequeue = new int[size];

        front = -1;
        rear = -1;
    }

    // Insert from Front
    public void insertFront(int value)
    {
        // Step 1: Check overflow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Step 2: Empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }

        // Step 3: Circular movement
        else if(front == 0)
        {
            front = size - 1;
        }

        // Step 4: Move front backward
        else
        {
            front--;
        }

        // Step 5: Insert element
        dequeue[front] = value;

        System.out.println(value + " Inserted at Front");
    }

    // Insert from Rear
    public void insertRear(int value)
    {
        // Step 1: Check overflow
        if((front == 0 && rear == size - 1) || (front == rear + 1))
        {
            System.out.println("Deque Overflow");
            return;
        }

        // Step 2: Empty Deque
        if(front == -1)
        {
            front = rear = 0;
        }

        // Step 3: Circular movement
        else if(rear == size - 1)
        {
            rear = 0;
        }

        // Step 4: Move rear forward
        else
        {
            rear++;
        }

        // Step 5: Insert element
        dequeue[rear] = value;

        System.out.println(value + " Inserted at Rear");
    }

    // Delete from Front
    public int deleteFront()
    {
        // Step 1: Check underflow
        if(front == -1)
        {
            System.out.println("Deque Underflow");
            return -1;
        }

        int value = dequeue[front];

        // Step 2: If single element
        if(front == rear)
        {
            front = rear = -1;
        }

        // Step 3: Circular movement
        else if(front == size - 1)
        {
            front = 0;
        }

        // Step 4: Move front forward
        else
        {
            front++;
        }

        System.out.println(value + " Deleted from Front");

        return value;
    }

    // Delete from Rear
    public int deleteRear()
    {
        // Step 1: Check underflow
        if(front == -1)
        {
            System.out.println("Deque Underflow");
            return -1;
        }

        int value = dequeue[rear];

        // Step 2: If single element
        if(front == rear)
        {
            front = rear = -1;
        }

        // Step 3: Circular movement
        else if(rear == 0)
        {
            rear = size - 1;
        }

        // Step 4: Move rear backward
        else
        {
            rear--;
        }

        System.out.println(value + " Deleted from Rear");

        return value;
    }

    // Display
    public void display()
    {
        if(front == -1)
        {
            System.out.println("Deque is empty");
            return;
        }

        System.out.println("Deque elements:");

        int i = front;

        while(true)
        {
            System.out.print(dequeue[i] + " ");

            if(i == rear)
            {
                break;
            }

            i = (i + 1) % size;
        }

        System.out.println();
    }

    // Get Front
    public int getFront()
    {
        if(front == -1)
        {
            System.out.println("Deque is empty");
            return -1;
        }

        return dequeue[front];
    }

    // Get Rear
    public int getRear()
    {
        if(front == -1)
        {
            System.out.println("Deque is empty");
            return -1;
        }

        return dequeue[rear];
    }
}
