class MyStackGeneric<T>
{
    private Object[] value;
    private int top = -1;
    private int stackMaxSize = 0;

    public MyStackGeneric(int size)
    {
        value = new Object[size];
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


// MAIN CLASS
class StackMain
{
    public static void main(String[] args)
    {
        // Integer Stack
        System.out.println("INTEGER STACK");

        MyStackGeneric<Integer> s1 = new MyStackGeneric<>(5);

        s1.push(10);
        s1.push(20);
        s1.push(30);
        s1.push(40);
        s1.push(50);

        s1.print();

        System.out.println("Peek: " + s1.peek());
        System.out.println("Pop: " + s1.pop());

        System.out.println("After popping:");
        s1.print();


        // String Stack
        System.out.println("\nSTRING STACK");

        MyStackGeneric<String> s2 = new MyStackGeneric<>(5);

        s2.push("Java");
        s2.push("Python");
        s2.push("SQL");

        s2.print();

        System.out.println("Peek: " + s2.peek());
        System.out.println("Pop: " + s2.pop());

        s2.print();


        // Double Stack
        System.out.println("\nDOUBLE STACK");

        MyStackGeneric<Double> s3 = new MyStackGeneric<>(5);

        s3.push(10.5);
        s3.push(20.5);
        s3.push(30.5);

        s3.print();

        System.out.println("Peek: " + s3.peek());
        System.out.println("Pop: " + s3.pop());

        s3.print();
    }
}
