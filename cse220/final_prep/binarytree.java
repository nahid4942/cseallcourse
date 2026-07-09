package cse220.final_prep;

import java.util.*;

public class binarytree {
    public static class Node {
        int data;
        Node left;
        Node right;
        public Node(int data){
            this.data=data;
            this.left=null;
            this.right=null;
        }
    }

    static Node root;

    public static void createtree(){
        // Creating a 20-node binary tree
        root = new Node(1);
        root.left = new Node(2);
        root.right = new Node(3);
        
        root.left.left = new Node(4);
        root.left.right = new Node(5);
        root.right.left = new Node(6);
        root.right.right = new Node(7);
        
        root.left.left.left = new Node(8);
        root.left.left.right = new Node(9);
        root.left.right.left = new Node(10);
        root.left.right.right = new Node(11);
        root.right.left.left = new Node(12);
        root.right.left.right = new Node(13);
        root.right.right.left = new Node(14);
        root.right.right.right = new Node(15);
        
        root.left.left.left.left = new Node(16);
        root.left.left.left.right = new Node(17);
        root.left.left.right.left = new Node(18);
        root.left.left.right.right = new Node(19);
        root.left.right.left.left = new Node(20);
    }

    // Inorder traversal to display the tree
    public static void inorder(Node node){
        if(node == null) return;
        inorder(node.left);
        System.out.print(node.data + " ");
        inorder(node.right);
    }

    public static void preorder(Node root){
        if(root==null){
            return;
        }
        System.out.print("-->"+root.data);
        preorder(root.left);
        preorder(root.right);

    }
    public static void postorder(Node root){
        if(root==null){
            return;
        }
       
        postorder(root.left);
        postorder(root.right);
         System.out.print("-->"+root.data);

    }
    public static void levelorder(Node root){
        if(root==null){
            return;
        }
         Queue<Node>q = new LinkedList<>();
         q.add(root);
         q.add(null);
         while(!q.isEmpty()){
            Node curr = q.remove();
            if(curr==null){
                  System.out.println(" ");
                  if(q.isEmpty()){
                    break;
                  }
                  else{
                    q.add(null);
                  }

            }else{
                System.out.print(curr.data+"");
                if(curr.left!=null){
                    q.add(curr.left);
                }
                if(curr.right!=null){
                    q.add(curr.right);
                }
            }
          
         } 
            
         
    }

    public static int outer_sum(Node root){
        if(root==null){
            return 0 ;
        }
        int outer = leftboundry(root)+rightboundry(root)+leafsum(root);
        int inner = total_sum(root)-outer;

          
        return inner;
    }

    public static int  leftboundry(Node root){
        if(root==null){
            return 0;
        }
        Node curr =null; 
       if(root.left!=null && root.right!=null){
        if(root.left!=null){
            curr=root.left;

        }else{
            curr=root.right;
        }

       
       }
        return root.data + leftboundry(curr); 



    }
     public static int  rightboundry(Node root){
        if(root==null){
            return 0;
        }
        Node curr =null; 
       if(root.left!=null && root.right!=null){
        if(root.right!=null){
            curr=root.right;

        }else{
            curr=root.left;
        }

       
       }
        return root.data + rightboundry(curr); 



    }

    public static int leafsum(Node root ){
        if(root==null){
            return 0;
        }
        if(root.left==null &&root.right==null){
           return root.data; 
        }
        return leafsum(root.left)+leafsum(root.right);

    }
    public static int  total_sum(Node root ){
        if(root==null){
            return 0;
        }
        int lh = total_sum(root.left);
        int rh = total_sum(root.right);
        return lh+rh+root.data;

    }

    

    public static void main(String[] args) {
        System.out.println("Binary Tree with 20 nodes");
        createtree();
        System.out.println("Inorder traversal: ");
        inorder(root);
        System.out.println("preorder");
        preorder(root);
        System.out.println("post order");
        postorder(root);
        System.out.println("level order");
        levelorder(root);
        System.out.println("leaf sum" + leafsum(root));
        System.out.println("left " + leftboundry(root));
        System.out.println("right" + rightboundry(root));
        System.out.println("total sum" + total_sum(root));
        System.out.println("inner sum" + outer_sum(root));


        
    }
    
}
