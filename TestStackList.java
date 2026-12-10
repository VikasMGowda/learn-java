public class TestStackList
{
    public static void main(String[] args) {
        StackArraylist stacklist = new StackArraylist(5);
        System.out.println(stacklist.pop());
        System.out.println(stacklist.peek());

        stacklist.push(10);
        stacklist.push(20);
        stacklist.push(30);

        System.out.println(stacklist.peek());
        System.out.println(stacklist.pop());
        System.out.println(stacklist.peek());

    }
}
