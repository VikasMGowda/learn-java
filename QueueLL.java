//Queue using Linked list
//Insertion : Rear
//Deletion : Front
//FIFO (First in First out)
//Time Complexity:
//Enqueue : O(1)
//Dequeue : O(1)
//peek : O(1)
//Display : O(n)
//IsEmpty : O(1)
//Space complex : one node uses O(1) space therefore total space used is O(n)


public class QueueLL
{
    NodeQLL front;
    NodeQLL rear;

    public QueueLL()
    {
        front = null;
        rear = null;
    }

    // isEmpty() - Check whether queue is empty
    public boolean isEmpty()
    {
        return front == null;
    }

    // enqueue() - Insert at rear
    public void enqueue(int value)
    {
        NodeQLL newNodeQ = new NodeQLL(value);

        if(isEmpty())
        {
            front = newNodeQ;
            rear = newNodeQ;
        }
        else
        {
            rear.next = newNodeQ;
            rear = newNodeQ;
        }

        System.out.println(value + " Inserted");
    }

    // dequeue() - Delete from front
    public int dequeue()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        int value = front.data;

        front = front.next;

        // If queue becomes empty
        if(front == null)
        {
            rear = null;
        }

        System.out.println(value + " Deleted");

        return value;
    }

    // peek() - Get front element
    public int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return front.data;
    }

    // getRear() - Get last element
    public int getRear()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }

        return rear.data;
    }

    // display() - Display all elements
    public void display()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return;
        }

        NodeQLL temp = front;

        while(temp != null)
        {
            System.out.print(temp.data);

            if(temp.next != null)
            {
                System.out.print(" ---> ");
            }

            temp = temp.next;
        }

        System.out.println();
    }
}

