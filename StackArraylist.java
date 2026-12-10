import java.util.ArrayList;

public class StackArraylist
{
    ArrayList<Integer> stack = new ArrayList<>();
    private int size;

    public StackArraylist(int size)
    {
        this.size = size;
    }

    // Push
    public void push(Integer data)
    {
        if(!isFull())
        {
            stack.add(data);
        }
        else
        {
            System.out.println("Stack is Full");
        }
    }

    // Pop
    public Integer pop()
    {
        if(!isEmpty())
        {
            return stack.removeLast();
        }
        else
        {
            return -1;
        }
    }

    // Peek
    public Integer peek()
    {
        if(!isEmpty())
        {
            return stack.get(stack.size() - 1);
        }
        else
        {
            return -1;
        }
    }

    // isEmpty
    public boolean isEmpty()
    {
        return stack.size() == 0;
    }

    // isFull
    public boolean isFull()
    {
        return stack.size() == size;
    }

    // Display
    public void display()
    {
        System.out.println(stack);
    }
}
