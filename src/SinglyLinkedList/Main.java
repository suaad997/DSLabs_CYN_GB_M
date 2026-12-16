package SinglyLinkedList;

public class Main {
    public static void main(String[] args) {
        SinglyLinkedList<String> slist=new SinglyLinkedList<String>();
        slist.addFirst("a");
        slist.addFirst("b");
        slist.addFirst("c");
        slist.addFirst("d");
        System.out.println(slist.removeFirst());
        System.out.println(slist.getFirst());

    }
}
