package DoublylinkedList;

public class Main {
    public static void main(String[] args) {
        DoublylinkedList<Integer> dlist= new DoublylinkedList<Integer>();
        dlist.addFirst(1);
        dlist.addFirst(2);
        dlist.addFirst(3);
        dlist.addLast(4);
        dlist.addLast(5);   //        2  1  4
        System.out.println(dlist.getFirst());  //3
        System.out.println(dlist.getLast()); // 5
        dlist.removeFirst();
        dlist.removeLast();
        dlist.display();//null<--header<-->2 <-->  1 <--> 4<-->trailer-->null

    }
}
