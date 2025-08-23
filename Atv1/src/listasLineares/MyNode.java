package listasLineares;

public class MyNode<E> {
    private E element;
    private MyNode<E> next;

    public MyNode(E e){
        this.element = e;
        this.next = null;
    }

    public void setNext(MyNode<E> next){
        this.next = next;
    }

    public MyNode<E> getNext() {
        return next;
    }

    public E getElement() {
        return element;
    }
}
