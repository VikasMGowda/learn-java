import java.util.ArrayDeque;
import java.util.Deque;

public class DequeueDemo {

    public static void main(String[] args) {
        DemoDeque();
    }

    public static void DemoDeque() {

        Deque<Integer> myqueue = new ArrayDeque<>();

        // Insertion

        myqueue.push(1);
        System.out.println(myqueue);

        myqueue.offer(2);
        System.out.println(myqueue);

        myqueue.offerFirst(3);
        System.out.println(myqueue);

        myqueue.offerLast(4);
        System.out.println(myqueue);

        // Deletion

        myqueue.pollFirst();
        myqueue.pollLast();

        // Insertion methods that can throw exceptions

        myqueue.add(5);
        System.out.println(myqueue);

        myqueue.addFirst(6);
        System.out.println(myqueue);

        myqueue.addLast(7);
        System.out.println(myqueue);

        // Removal methods

        System.out.println(myqueue.removeFirst());
        System.out.println(myqueue.removeLast());
        System.out.println(myqueue.pop());

        // Retrieval methods

        System.out.println(myqueue.peek());
        System.out.println(myqueue.poll());
    }
}
