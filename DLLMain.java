package Linkedlist;

public class DLLMain {
    public static void main(String[] args) {
        DLL list = new DLL();
        list.insertFirst(5);
        list.insertFirst(2);
        list.insertFirst(3);
        list.insertFirst(8);
        list.insertLast(11);
        list.displayDll();
        list.insert(13,5);
        list.displayDll();

    }
}
