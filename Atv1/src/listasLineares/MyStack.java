package listasLineares;

public class MyStack<E> {
    private MyNode<E> top;   // topo da pilha

    public MyStack() { }

    public MyStack(E e){
        top = new MyNode<>(e);
    }

    public void push(E e){
        MyNode<E> newN = new MyNode<>(e);
        newN.setNext(top);
        top = newN;
    }

    public E pop(){
        if (isEmpty()) {
            throw new IllegalStateException("Pilha vazia");
        }
        E value = top.getElement();
        top = top.getNext();
        return value;
    }

    public MyNode<E> getTop() {
        return top;
    }

    public boolean isEmpty() {
        return top == null;
    }

    public void clear(){
        top = null;
    }
}
