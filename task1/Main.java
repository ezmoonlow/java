public class Main {
    public static void main(String[] args) {
        GenericStack<Integer> stack = new GenericStack<>();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        System.out.println(stack);
        System.out.println("Размер: " + stack.getSize());
        System.out.println("Верхний элемент: " + stack.peek());
        System.out.println("Удален: " + stack.pop());
        System.out.println(stack);
        System.out.println("Стек пуст: " + stack.isEmpty());
    }
}
