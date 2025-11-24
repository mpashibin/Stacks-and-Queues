import java.util.EmptyStackException;

public class StackDA<E> {
    private DynamicArray<E> dynamicArray;

    public StackDA() { dynamicArray = new DynamicArray<>(); }

    public void push(E element) { dynamicArray.add(element); }

    public E pop() {
        if (isEmpty()) { throw new EmptyStackException(); }

        return dynamicArray.removeAt(dynamicArray.size() - 1);
    }

    public E peek() {
        if (isEmpty()) { throw new EmptyStackException(); }
        return dynamicArray.get(dynamicArray.size() - 1);
    }

    public boolean isEmpty() { return dynamicArray.isEmpty(); }

    public int size() { return dynamicArray.size(); }

    public String toString() {
        StringBuilder sb = new StringBuilder();

        for(int i = 0; i < dynamicArray.size(); i++) {
            sb.append("[ " + dynamicArray.get(i) + " ] \n");
        }
        return sb.toString();
    }
}
