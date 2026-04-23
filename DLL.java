package Linkedlist;

public class DLL {

    private Node head;
 //   private Node tail;
    private int size;

    public DLL() {
        this.size = 0;
    }

    public void insert(int value, int index){
        Node node=new Node(value);
        Node temp=head;
        if(index==0){
            insertFirst(value);
            return;
        }
        for(int i=1;i<index;i++){
            temp=temp.next;
        }
        Node nextNode=temp.next;

        temp.next=node;
        node.prev=temp;

        node.next=nextNode;
        if(nextNode != null){
            nextNode.prev=node;
        }
    }

    public void insertLast(int val){
        Node node = new Node(val);
        Node temp=head;
        if(head==null){
            node.prev=null;
            head=node;
            return;
        }
        while(temp.next != null){
            temp=temp.next;
        }
        temp.next=node;
        node.prev=temp;
        node.next=null;
    }

    public void insertFirst(int value) {
        Node node = new Node(value);
        node.next=head;
        node.prev=null;
       if(head != null)
         {
              head.prev=node;
         }
        head=node;
//               OR

//        if(head == null){
//            head = tail = node;
//        } else {
//            node.next = head;
//            head.prev = node;
//            head = node;
//        }
        size++;

    }

    public void displayDll(){
        Node temp=head;
        Node last=null;
        while (temp != null){
            System.out.print(temp.val+"->");
            last=temp;
            temp=temp.next;
        }
        System.out.println("END");
//
//        System.out.println("Print in reverse order");
//        while(last != null){
//            System.out.print(last.val + "->");
//            last = last.prev;
//        }
//        System.out.println("START");

    }

    private class Node{
        private int val;
        private Node next;
        private Node prev;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next, Node prev) {
            this.val = val;
            this.next = next;
            this.prev = prev;
        }
    }

}
