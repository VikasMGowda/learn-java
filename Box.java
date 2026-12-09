// Section 3: A generic class. T is a placeholder for a type chosen by the user of the class.
public class Box<T> {
    private T value;

    // The constructor takes a T. Note: no <T> after the constructor name.
    public Box(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }

    public void set(T newValue) {
        this.value = newValue;
    }

    public boolean isEmpty() {
        boolean empty = (value == null);
        return empty;
    }

    @Override
    public String toString() {
        String description = "Box[" + value + "]";
        return description;
    }
}
