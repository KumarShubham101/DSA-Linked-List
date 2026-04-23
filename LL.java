package Linkedlist;

public class LL {
    private Node head;
    private Node tail;
    private int size;

    public LL() {
        this.size = size;
    }



    public int delete(int index){
        if(index == 0){
            return deleteFirst1();
        }
        if(index == size-1){
            return deleteLast();
        }
        Node prev = get(index-1);
        int value = prev.next.val;
        prev.next=prev.next.next;

        return value;
    }

    public Node findValue(int value){
        Node node = head;
        while(node != null){
            if(node.val==value){
                return node;
            }
            node=node.next;
        }
        return null;
    }

    public Node get(int index) {
        Node node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }

    public int deleteLast(){
        if(size <=1){
            return deleteFirst1();
        }
        int value=tail.val;
        Node temp=head;
        for(int i=1; i<size-2; i++){
            temp=temp.next;
        }
        tail=temp.next;
        tail.next=null;

        return value;
    }

    public void deleteFirst(){
//        Node temp=head;
//        temp=temp.next;
//        head=temp;

//        or

        head = head.next;
    }

    public int deleteFirst1(){
        int value=head.val;
        head=head.next;
        if(head==null){
            tail = null;
        }
        size--;
        return value;
    }


    public void insert(int val, int index){
        if(index==0){
            insertFirst(val);
            return;
        }
        if(index==size){
            insertLast(val);
        }
        Node temp=head;
        for(int i=1; i<index; i++){
            temp=temp.next;
        }
        Node newnode = new Node(temp.next, val);
        temp.next=newnode;

        size++;
    }
    public void insertLast(int val){
        if(tail==null){
            insertFirst(val);
            return;
        }
        Node node= new Node (val);
        tail.next=node;
        tail=node;
        size +=1;
    }
    public void insertFirst(int val){
        Node node = new Node(val);
        node.next=head;
        head=node;
        if(tail==null){
            tail=head;
        }
        size += 1;
    }
    public void display(){
        Node temp=head;
        while (temp != null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println("end");
    }

    private  class Node{
       private int val;
       private Node next;

       public Node(int val) {
           this.val = val;
       }

        public Node(Node next, int val) {
            this.next = next;
            this.val  = val;
        }
    }
}
