package Linkedlist;

public class Main {
    public static void main(String[] args) {
        LL list = new LL();
        list.insertFirst(3);
        list.insertFirst(7);
        list.insertFirst(8);
        list.insertFirst(17);
        list.insertLast(9);
        list.insertLast(11);
        list.insert(30,3);
        list.display();
        //list.deleteFirst();
        //System.out.println(list.deleteFirst1());
       // System.out.println(list.deleteLast());

        System.out.println(list.delete(3));

        list.display();
        System.out.println(list.findValue(3));
        list.get(3);

    }
}
