public class MyStackGeneric
{
    public long[] value;
    private int top = -1;
    private int stackMaxSize = 0;

    public MyStackGeneric(int size)
    {
        this.value = new long[size];
        stackMaxSize = size;
    }

    public void push(long data)
    {
        if (top == stackMaxSize - 1)
        {
            System.out.println("Push failed! Stack is full");
            return;
        }

        top++;
        value[top] = data;
    }

    public long pop()
    {
        if (top == -1)
        {
            System.out.println("Pop failed! Stack is empty");
            return -1;
        }

        long data = value[top];
        top--;
        return data;
    }

    public long peek()
    {
        if (top == -1)
        {
            System.out.println("Peek failed! Stack is empty");
            return -1;
        }

        return value[top];
    }

    public void print()
    {
        if (top == -1)
        {
            System.out.println("Stack is empty");
            return;
        }

        for (int i = top; i >= 0; i--)
        {
            System.out.println("[ " + i + " ] --> " + value[i]);
        }
    }
}
