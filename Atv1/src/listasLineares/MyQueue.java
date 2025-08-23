package listasLineares;

public class MyQueue<E> {
    private MyNode<E> first; // início da fila
    private MyNode<E> last;  // fim da fila

    public MyQueue() {}

    public MyQueue(E e){
        MyNode<E> newN = new MyNode<>(e);
        first = newN;
        last = newN;
    }

    public void enqueue(E e){
        MyNode<E> n = new MyNode<>(e);

        if (isEmpty()) {
            first = n;
            last = n;
        } else {
            last.setNext(n);
            last = n;
        }
    }

    public E dequeue(){
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        E value = first.getElement();
        first = first.getNext();

        if (first == null) {
            last = null;
        }

        return value;
    }

    public boolean isEmpty() {
        return first == null;
    }

    public E peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Fila vazia");
        }
        return first.getElement();
    }
}
