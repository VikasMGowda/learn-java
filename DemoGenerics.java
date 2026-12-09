
import java.util.ArrayList;

public class DemoGenerics {
    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(10);
        
        mystack.push(5);
        mystack.push(6);
        Integer a = mystack.peek();
        System.out.println(mystack.peek());

        StackGenerics<String> myStackStr = new StackGenerics<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek());

        Box<Integer> myBox = new Box<>(10);
        myBox.set(10);
        System.out.println(myBox.get());

        Pair<String, Integer> myPair = new Pair<>("algo", 365);
        System.out.println(myPair.toString());

        ArrayList<Integer> myList  = new ArrayList<>();
        myList.add(10);

        ArrayList<String> myArrayList  = new ArrayList<>();
        myArrayList.add("algo");
        myArrayList.add("algo");
        myArrayList.remove("algo");

        System.out.println(myArrayList.size());
        System.out.println(myArrayList.getFirst());
        System.out.println(myArrayList.getLast());
        System.out.println(myArrayList.get(0));
        System.out.println(myArrayList.contains("algo"));


    }
}
