package CircularLinkedList;

public class Main {
    public static void main(String[] args) {
        CircularLinkedList<String> clist=new CircularLinkedList<String>();
        clist.addFirst("ali");    //
        clist.addFirst("saleh");
        clist.addLast("Ahmed");
        clist.addLast("mohmmed");
        clist.addLast("sam");
        clist.removeFirst();  //   ali ahmed mohmmed
        clist.removeLast();
//        System.out.println(clist.getFirst()); // ali
//        System.out.println(clist.getLast());// saleh
        clist.display();//   ali -->ahmed--> mohmmed--> go first(ali)
        clist.rotate();
        clist.display();// ahmed--> mohmmed-->ali --> go first(ahmed)

        clist.rotate(); //ali ahmed saleh



    }
}
