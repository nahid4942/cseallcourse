

public class BinaryTree {
    public static class Node{
        int data;
        Node left;
        Node right;

        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }
    public static Node root ;

    public void array_to_tree(int arr[]){
        //we need take each element and create a node with that and make a tree 

        Node newnode = new Node(arr[0]);
        root=newnode;

        for(int i = 1; i<arr.length;i++){
            insert(root, i);
        }
         

    }
     public void insert(Node root , int data){
        Node newnode = new Node(data);

        if(root.left==null){
            insert(root.left, data);

        }
        if(root.left==null){
            insert(root.right, data);

        }
        }
        public void print(Node tree ){
            print(root.left);
            System.out.println("-->"+ root.data);
             print(root.left);
        }

    public static void main(String[] args) {

       int  arr[]={1,2,3,4,5,6,7,8,9};
       BinaryTree tree = new BinaryTree();
       tree.array_to_tree(arr);
       tree.print(root);    



        
        
    }
    
}
