package chitkara.generics;

public class generics_01<T> extends User {

    private T[] items = (T[]) new Object[10];
    private int count;

    public void add(T item) {
        items[count] = item;
        count++;
    }

    public T get(int index) {
        return items[index];
    }
}
