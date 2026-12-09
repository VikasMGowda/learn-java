public class StackGenerics<T> {

    private int top = -1;
    private final Object[] values;

    // Constructor
    public StackGenerics(int sizeOfStack) {
        if (sizeOfStack < 0) {
            throw new IllegalArgumentException("Stack size cannot be negative");
        }

        this.values = new Object[sizeOfStack];
    }

    // push()
    public void push(T value) {
        if (top == values.length - 1) {
            throw new IllegalStateException("Stack is full");
        }

        values[++top] = value;
    }

    // peek()
    @SuppressWarnings("unchecked")
    public T peek() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }

        return (T) values[top];
    }

    // pop()
    @SuppressWarnings("unchecked")
    public T pop() {
        if (top == -1) {
            throw new IllegalStateException("Stack is empty");
        }

        T value = (T) values[top];

        values[top] = null;
        top--;

        return value;
    }

    // isEmpty()
    public boolean isEmpty() {
        return top == -1;
    }

    // isFull()
    public boolean isFull() {
        return top == values.length - 1;
    }

    // size()
    public int size() {
        return top + 1;
    }
}
