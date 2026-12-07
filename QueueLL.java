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
        front null;
        rear null;
    }


    public void boolean isEmpty()
    {

    }

    //enqueue
    public void enqeue(int value)
    {
        Node newNodeQ = new Node(value);

        if(isEmpty())
        {
            front = newNodeQ;
            rear = newNodeQ;
        }

        else
        {
            rear.next = newNodeQ;
            rear  = newNodeQ;
        }

        System.out.println(value + " Inserted");

        //dequeue
        public int dequeue()
        {
            if(isEmpty())
            {
                System.out.println("Queue is empty");
                return -1;
            }

            int value = front.data;

            front = front.next;

            
        }
    }

}
