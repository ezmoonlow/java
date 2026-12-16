import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        GenericStack<Integer> stack = new GenericStack<>();
        stack.push(10);
        stack.push(20);

        ArrayList<Integer> items = new ArrayList<>();
        items.add(20);
        items.add(30);
        items.add(30);
        items.add(40);

        stack.addAll(items);
        System.out.println(stack);
    }
}
