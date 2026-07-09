package cse220.linkedlist;
public class test{
    public static void main(String[] args) {
        System.out.println("hello world ");
        System.out.println("lest start with linked list  ");
        
        Function ll = new Function();
        ll.addfirst(1);
        ll.addfirst(2);
        ll.addfirst(3);
        ll.addfirst(4);
        ll.addfirst(5);
        ll.addfirst(6);
        ll.addfirst(7);
        ll.addfirst(8);
        ll.addfirst(9);
        ll.addfirst(10);
        Node head = null;
        ll.printlist(head);

    }
}