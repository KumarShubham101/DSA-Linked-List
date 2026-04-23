package Linkedlist;

public class CLL {
    private Node head;
    private Node tail;

    public CLL() {
        this.head = null;
        this.tail = null;
    }

    public void delete(int value){

        if(head==null){
            return;
        }
        if(head.val==value){
            if(head == tail){
                head = tail = null;
                return;
            }
            head=head.next;
            tail.next=head;
            return;
        }
//        while(temp.next.val != value){
//            temp=temp.next;
//        }
//        temp.next=temp.next.next;
        Node temp=head;
       do{
           if(temp.next.val==value){
               if(temp.next==tail){
                   tail=temp;
               }
               temp.next=temp.next.next;
               return;
           }
           temp=temp.next;

       }while(temp != head);
    }

    public void insert(int value){
        Node node=new Node(value);
        if(head==null){
            head= tail=node;
            return;
        }
        tail.next=node;
        node.next=head;
        tail=node;
    }

    public void display(){
        Node node=head;
        if(head != null){
            do{
                System.out.print(node.val+"->");
                node=node.next;
            }while(node != head);

              System.out.println("HEAD");
        }
        //System.out.println("HEAD");
    }

    private class Node{
        int val;
        Node next;

        public Node(int val) {
            this.val = val;
        }

        public Node(int val, Node next) {
            this.val = val;
            this.next = next;
        }
    }

}
