package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("a");  //    b --> a--> c  -->null
        slist.addFirst("b");
        slist.addFirst("v");
        slist.addLast("c");
        slist.addLast("d");
        slist.removeLast();
        slist.removeFirst();
        System.out.println(slist.getFirst());//b
        System.out.println(slist.getLast());//c
        slist.display();


    }
}
