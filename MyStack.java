public class MyStackGeneric<T>
{
    private Object[] value;
    private int top = -1;
    private int stackMaxSize = 0;

    public MyStackGeneric(int size)
    {
        this.value = new Object[size];
        stackMaxSize = size;
    }

    public void push(T data)
    {
        if (top == stackMaxSize - 1)
        {
            System.out.println("Push failed! Stack is full");
            return;
        }

        top++;
        value[top] = data;
    }

    public T pop()
    {
        if (top == -1)
        {
            System.out.println("Pop failed! Stack is empty");
            return null;
        }

        T data = (T) value[top];
        value[top] = null;
        top--;

        return data;
    }

    public T peek()
    {
        if (top == -1)
        {
            System.out.println("Peek failed! Stack is empty");
            return null;
        }

        return (T) value[top];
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
