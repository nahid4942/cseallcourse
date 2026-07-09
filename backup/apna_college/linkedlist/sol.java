public class sol {
        public static void main(String[] args) {
        // Node newnode = new Node(10);
        // System.out.println(newnode.data);
        // int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

        // singlelinkedlist list = new singlelinkedlist();
        // list.Arraytolist(arr);
        // list.printlist(head);
        singlelinkedlist.addfirst(10);
        singlelinkedlist.addfirst(20);
        singlelinkedlist.addfirst(30);
        singlelinkedlist.addfirst(40);
        singlelinkedlist.addfirst(50);
        singlelinkedlist.addfirst(60);
        singlelinkedlist.addlast(11);
        singlelinkedlist.addlast(12);
        // list.printlist(head);
        // System.out.println("size :" + size);
        // System.out.println(list.removefirst());
        // System.out.println(list.removelast());
        // list.printlist(head);
        // System.out.println();
        // list.findtail(head);

        // System.out.println("before reverse");
        // list.printlist(head);
        // list.remove_nth_node_fromlast(3, head);
        // System.out.println("after removing nTh");
        // list.printlist(head);
        // list.printlist(list.revereselist(head));
        singlelinkedlist.sortlist(singlelinkedlist.head);
        singlelinkedlist.printlist(singlelinkedlist.head);

    }

    
}
