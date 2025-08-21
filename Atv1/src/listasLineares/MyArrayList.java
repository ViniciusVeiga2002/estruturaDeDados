package listasLineares;

public class MyArrayList<T> {
    private Object[] array;
    private int size;

    public MyArrayList() {
        this(5);
    }

    public MyArrayList(int capacity) {
        if (capacity < 0) throw new IllegalArgumentException("Capacidade negativa: " + capacity);
        this.array = new Object[capacity];
        this.size = 0;
    }

    private void ensureCapacity(int minCapacity) {
        if (minCapacity <= array.length) return;

        int oldCap = array.length;
        int newCap = oldCap + (oldCap / 2) + 1;
        if (newCap < minCapacity) newCap = minCapacity;

        Object[] novoArray = new Object[newCap];
        for (int i = 0; i < size; i++) {
            novoArray[i] = array[i];
        }
        array = novoArray;
    }

    public void add(T e) {
        ensureCapacity(size + 1);
        array[size++] = e;
    }

    public void add(int index, T e) {
        rangeCheckForAdd(index);
        ensureCapacity(size + 1);
        for (int i = size; i > index; i--) {
            array[i] = array[i - 1];
        }
        array[index] = e;
        size++;
    }

    public T remove(int index) {
        rangeCheck(index);
        T old = (T) array[index];
        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        size--;
        return old;
    }

    public boolean remove(Object o) {
        int idx = indexOf(o);
        if (idx >= 0) {
            remove(idx);
            return true;
        }
        return false;
    }

    public T set(int index, T e) {
        rangeCheck(index);
        T old = (T) array[index];
        array[index] = e;
        return old;
    }

    public T get(int index) {
        rangeCheck(index);
        T val = (T) array[index];
        return val;
    }

    public boolean contains(Object o) {
        return indexOf(o) >= 0;
    }

    public int indexOf(Object o) {
        if (o == null) {
            for (int i = 0; i < size; i++) {
                if (array[i] == null) return i;
            }
        } else {
            for (int i = 0; i < size; i++) {
                if (o.equals(array[i])) return i;
            }
        }
        return -1;
    }

    public Object[] toArray() {
        Object[] result = new Object[size];
        for (int i = 0; i < size; i++) {
            result[i] = array[i];
        }
        return result;
    }

    public int size() { return size; }

    private void rangeCheck(int index) {
        if (index < 0 || index >= size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }

    private void rangeCheckForAdd(int index) {
        if (index < 0 || index > size)
            throw new IndexOutOfBoundsException("Index: " + index + ", Size: " + size);
    }
}
