import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class GenericStack<E> {
    private E[] arr = (E[]) new Object[2];
    private int size = 0;

    public int getSize() {
        return size;
    }

    public E peek() {
        return arr[size - 1];
    }

    public void push(E o) {
        if (size == arr.length) {
            E[] newArr = (E[]) new Object[arr.length * 2];
            for (int i = 0; i < size; i++) {
                newArr[i] = arr[i];
            }
            arr = newArr;
        }
        arr[size] = o;
        size++;
    }

    public E pop() {
        E o = peek();
        size--;
        arr[size] = null;
        return o;
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public void addAll(ArrayList<E> items) {
        List<E> existing = new ArrayList<>();
        for (int i = 0; i < size; i++) {
            existing.add(arr[i]);
        }
        for (E item : items) {
            if (!existing.contains(item)) {
                push(item);
                existing.add(item);
            }
        }
    }

    @Override
    public String toString() {
        return "стек: " + Arrays.toString(Arrays.copyOf(arr, size));
    }
}
