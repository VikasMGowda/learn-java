
import java.util.HashMap;

public class DemoGenerics {
    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(10);
        mystack.push(5);
        mystack.push(6);
        System.out.println(mystack.peek());

        StackGenerics<String> myStackStr = new StackGenerics<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek());

        Box<Integer> myBox  = new Box<>(10);
        myBox.set(10);
        System.out.println(myBox.get());

        Pair<String, Integer> myPair = new Pair<>("algo", 365);
        System.out.println(myPair.toString());

        HashMap<String, Integer> myHashMap = new HashMap<>();
        myHashMap.put("algo" , 365);

    }
}
