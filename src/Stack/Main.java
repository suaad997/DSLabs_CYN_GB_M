package Stack;

public class Main {
    public static void main(String[] args) {
      //  LinkedStack<Integer> lstack=new LinkedStack<Integer>();
        ArrayStack<Integer> lstack=new ArrayStack<Integer>();

        lstack.push(1);
        lstack.push(2);
        lstack.push(8);
        lstack.push(7);
        lstack.push(6);    //
        System.out.println("top is :"+lstack.top());
        lstack.pop();
        lstack.pop();
        lstack.display();


    }
}
