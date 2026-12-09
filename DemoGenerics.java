public class DemoGenerics {
    public static void main(String[] args) {
        StackGenerics<Integer> mystack = new StackGenerics<>(10);
        mystack.push(5);
        mystack.push(6);
        System.out.println(mystack.peek());

        StackGenerics<String> myStackStr = new StackGenerics<>(10);
        myStackStr.push("algo");
        System.out.println(myStackStr.peek());
    }
}
