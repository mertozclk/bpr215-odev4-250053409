import java.util.Arrays;
import java.util.NoSuchElementException;

@SuppressWarnings("unchecked")
public class MinHeap<T extends Comparable<T>> {

    private static final int INITIAL_CAPACITY = 4;

    private Object[] elements;
    private int size;

    public MinHeap() {
        this.elements = new Object[INITIAL_CAPACITY];
        this.size = 0;
    }

    public void insert(T item) {
        if (size == elements.length) {
            elements = Arrays.copyOf(elements, elements.length * 2);
        }
        elements[size] = item;
        siftUp(size);
        size++;
    }

    public T removeMin() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        T minElement = (T) elements[0];
        size--;
        if (size > 0) {
            elements[0] = elements[size];
            elements[size] = null;
            siftDown(0);
        } else {
            elements[0] = null;
        }
        return minElement;
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Heap is empty.");
        }
        return (T) elements[0];
    }

    public boolean isEmpty() {
        return size == 0;
    }

    public int size() {
        return size;
    }

    private void siftUp(int index) {
        int currentIndex = index;
        T currentItem = (T) elements[currentIndex];

        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            T parentItem = (T) elements[parentIndex];

            if (currentItem.compareTo(parentItem) >= 0) {
                break;
            }

            elements[currentIndex] = parentItem;
            currentIndex = parentIndex;
        }
        elements[currentIndex] = currentItem;
    }

    private void siftDown(int index) {
        int currentIndex = index;
        T currentItem = (T) elements[currentIndex];

        while (true) {
            int leftIndex = 2 * currentIndex + 1;
            int rightIndex = 2 * currentIndex + 2;
            int smallestIndex = currentIndex;

            if (leftIndex < size && ((T) elements[leftIndex]).compareTo((T) elements[smallestIndex]) < 0) {
                smallestIndex = leftIndex;
            }
            if (rightIndex < size && ((T) elements[rightIndex]).compareTo((T) elements[smallestIndex]) < 0) {
                smallestIndex = rightIndex;
            }
            if (smallestIndex == currentIndex) {
                break;
            }

            elements[currentIndex] = elements[smallestIndex];
            currentIndex = smallestIndex;
        }
        elements[currentIndex] = currentItem;
    }
}