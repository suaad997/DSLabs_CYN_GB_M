package Stack;

import DoublylinkedList.DoublylinkedList;
import SinglyLinkedList.SinglyLinkedList;

public class DLinkedStack<E> implements Stack<E> {
    DoublylinkedList<E> slist = new DoublylinkedList<E>();
    @Override
    public void push(E data) {
         slist.addFirst(data);
    }

    @Override
    public E top() {
        return slist.getFirst();
    }

    @Override
    public E pop() {
        return slist.removeFirst();
    }

    @Override
    public int size() {
        return slist.size();
    }

    @Override
    public boolean isEmpty() {
        return slist.isEmpty();
    }

    public void display(){
        slist.display();

    }
}
