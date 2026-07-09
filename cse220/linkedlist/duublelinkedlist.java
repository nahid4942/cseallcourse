package cse220.linkedlist;

public class duublelinkedlist {

     public static class Node {

        int data;
        Node next;
        Node prev;
        public Node(int data){

            this.data=data;
            this.next=null;
            this.prev=null;



        }

    }
   

    public static Node head;
    public static Node tail;

    public void addFirst(int data){
        if (head==null) {
            Node newnode=new Node(data); 
            head=tail=newnode;
        }

        Node newnode=new Node(data);
        newnode.next=head;
        head.prev=newnode;
        head=newnode;


    }

    public  static void print(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
            
        }
    }
    public void reverse(Node head){
        if(head==null){
            return;
        }
        
       Node temp ;
       Node curr=head;
        while(curr!=null){
            temp = curr.prev;
            curr.prev=curr.next;
            curr.next=temp;
            curr=curr.prev;
        }
    }

    public static void main(String[] args) {
        duublelinkedlist ss = new duublelinkedlist();



        ss.addFirst(11);
         ss.addFirst(12);
         ss.addFirst(13);
         ss.addFirst(14);
         ss.addFirst(15);
         ss.addFirst(16);
         ss.addFirst(17);
         ss.addFirst(18);
         ss.addFirst(19);
         ss.addFirst(20);


        
    }
}
