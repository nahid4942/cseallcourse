package cse220.linkedlist;


public class singlelinkedlist {

    public static class Node {

        int data;
        Node next;
        public Node(int data){

            this.data=data;
            this.next=null;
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
        head=newnode;


    }

    public  static void print(Node head){
        Node temp = head;
        while (temp!=null){
            System.out.print(temp.data+"-->");
            temp=temp.next;
            
        }

    }
    public Node findtail(){
        if(head==null){
            return null;
        }
        Node temp = head;
        while(temp.next!=null){
            temp=temp.next;


        }
        tail=temp;
        return tail;
    }
    public void addlast(int data){
        if(head==null){
            return;
        }
        Node newnode = new Node(data);
        tail=findtail();
        tail.next=newnode;
        tail=newnode;

    }
    public boolean inlist( int data){
        if(head==null){
            return false;
        }
        
        Node temp =head;
        while(temp!=null){
            if(temp.data==data){
                  return  true;
            }
            temp=temp.next;
        }
        
         
        return false;
    }
    public void delete_nth(int idx){
        Node temp =head;
        if(head==null){
            return;
        }
        
        for(int i=1;i<idx-1;i++){

            temp=temp.next;

            
        }
        Node temp2=temp.next.next;
        temp.next=temp2;
        


    }

    public void reverselist(Node head){
        if(head==null){
            return;
        }
        if(head.next==null){
            return;
        }

        Node prev = null;
        Node curr=tail=head;
        Node next=null;
        while(curr!=null){
            next=curr.next;
            curr.next=prev;
            prev=curr;
            curr=next;
        }
        singlelinkedlist.head=prev;

    }

    public boolean  DetectCycle(Node head){
        if(head==null){
            return false ;
        }
        if(head.next==tail){
            System.out.println("the list is cycle");
            return true;
        }
       Node slow = head;
       Node fast =head;
       while(slow!=null && fast!=null){
        slow=slow.next;
        fast=fast.next.next;
        if(slow==fast){
            return true ;
        }
       }
       return false;
    }

    public int search(int data){
        if(head==null){
            return -1;

        }
        Node temp = head;
        int i =0;

        while(temp!=null){
            if(head.data==data){
                return i;
            }
            
            temp=temp.next;
             i++;

            
            
        }
        return i;
    }

   public  static Node mergelist(Node l1 , Node l2){

    if(l1==null && l2==null){
        return null;

    }
    Node dummy =new Node(0);
    Node temp =dummy;
    while(l1!=null && l2!=null){
        if(l1.data<=l2.data){
            temp.next=l1;
            l1=l1.next;
        }else{
            temp.next=l2;
            l2=l2.next;
        }

    }
    if(l1!=null){
        temp.next=l1;
    }else if(l2!=null){
        temp.next=l2;
    }


    return dummy;
   }
   public Node copylist(Node head){
    Node l2 = new Node(head.data);
    Node newt = l2;
    Node old =head;

    while(old!=null){
        newt.next=new Node(old.data);

    }

    return l2;
   }



   public Node findmid(Node head){

    Node slow =head;
    Node fast = head;
     
    while(slow!=null && fast!=null){
        slow=slow.next;
        fast=fast.next.next;
    }
    return slow;



   }

   public boolean palindrome(){
    if(head==null || head.next!=null){
        return true;
    }
    //step1 -find mid
    Node mid = findmid(head);
    //step2 reverse 2nd half 
    Node prev =null;
    Node curr=mid;
    Node next;

    while(curr!=null){
        next=curr.next;
        curr.next=prev;
        prev=curr;
        curr=next;
    }
    Node right = prev;
    Node left=head;

    while(right!=null){
        if(left.data!=right.data){
            return false;
        }
        left=left.next;
        right=right.next;
    }

    return true;
   }
   public void removedup(Node head){
    Node temp = head;
    Node temp2=head.next;
    while(temp2!=null){
        if(temp.data==temp2.data){
            Node temp3 = temp2.next;
            temp.next=temp3;
            temp=temp.next;
            temp2=temp.next;

        }
        else{
            temp2=temp.next;
        }

    }


    
   }


    public static void main(String[] args) { 
        System.err.println("lets start with Nodes");
        singlelinkedlist ll = new singlelinkedlist();
        singlelinkedlist ss = new singlelinkedlist();

        ll.addFirst(1);
        ll.addFirst(2);
        ll.addFirst(3);
        ll.addFirst(3);
        ll.addFirst(2);
        ll.addFirst(0);
       /*  ll.addFirst(7);
        ll.addFirst(8);
        ll.addFirst(9);
        ll.addFirst(10);*/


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
       // ll.print(head);
      //  System.err.println(" ");
       // System.out.println("the data is  in list "+ll.inlist(5));
      // ll.delete_nth(5);
       //ll.reverselist(head);
       
       //ll.print(head);
       //System.out.println("number found at index :"+ll.search(5));
       
       print(mergelist(ll.head, ss.head));
       System.out.println(" is is palindrome "+ll.palindrome());
       
        
            




        }
    
}
