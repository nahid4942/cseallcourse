package cse220.tree;

public class tree {
    public static class  Node{
        int data ;
        Node left;
        Node right;
        public Node(){}
        public Node(int data){
            this.data= data;
            this.left=null;
            this.right= null;
        }
    }

    public static Node root;
    public static Node level;
    public void addtotree(int data , String direction ){
        Node newnode = new Node(data);
        if(root!=null){
            root=newnode;
        }
        if(direction=="left"){
            root.left=newnode;
        }
        if(direction=="right"){
            root.right=newnode;
        }
        
    

    }

    public void preorder(){

    }
    

    public static void main(String[] args) {

        System.out.println("hello world ");
        System.out.println("in order - 50, 90 ");
        




    }
    
}
