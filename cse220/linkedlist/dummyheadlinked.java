package cse220.linkedlist;


public class dummyheadlinked{

    Node dummy;
    public static Node head;
    public static Node tail;

    public dummyheadlinked(){
            dummy = new Node(0);
            

        }

    public void addfirst(int data){
        if(head!=null){
            return;

        }
        Node newnode = new Node(data);
        
        newnode.next=head;
        head.prev=newnode;
        head=newnode;
        dummy.next=head;
        newnode.prev=dummy;

    }
 
    public class Node {
       
        int data;
        Node next;
        Node prev;
        
        
        
        public Node(int data){

            this.data=data;
            this.next=null;
            this.prev=null;
            

        }
    }
}