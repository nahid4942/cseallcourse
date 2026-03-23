package cse220.linkedlist;

public class Function {
    public static Node head;
    public static Node tail;

    public void addfirst(int data){
        if(head==null){
            Node newnode = new Node(data);
            head=tail=newnode;

        }
        Node newnode = new Node(data);
        newnode.next=head;
        head=newnode;
    }
    public void removefirst(){
        if(head==null){
            
        }
        head=head.next;
    }

    public void printlist(Node head){
        Node temp=head;
        while(temp!=null){
            System.out.println(temp.data+"-->");
        }
    }
    

    
}
