package cse220.stack;

import java.util.*;



public class stackb {
    public static  Stack<Integer> addtobottom(int data , Stack<Integer> s){
        Stack<Integer> n= new Stack<>();
        n.push(data);
        while(!s.isEmpty()){
            int t =s.pop();
            n.push(t);
        }
        while(!n.isEmpty()){
            int t =n.pop();
            s.push(t);
        }
        return n;


    }
    public static void  print(Stack<Integer> s){
        while(!s.isEmpty()){
            System.err.println(s.peek());
            s.pop();
        }

    }
    public static Stack<String> revStack(Stack<String> s){
        if(s.isEmpty()){
            return s;
        }
        String top = s.pop();
        revStack(s);
        insertAtBottom(s, top);
        return s;
    }

    public static void insertAtBottom(Stack<String> s, String data){
        if(s.isEmpty()){
            s.push(data);
        } else {
            String top = s.pop();
            insertAtBottom(s, data);
            s.push(top);
        }
    }
    public void sorted( int []arr1, int []arr2){
         Stack<Integer>s=new Stack<>();

        for(int i = 0; i<arr1.length-1;i++){
            s.push(arr1[i]);
            s.push(arr2[i]);
            
        }
        print(s);
        
    }
    public void sortarray( int []arr1, int []arr2){
        Stack<Integer>s=new Stack<>();

        for(int i =0;i<arr1.length-1;i++){

            if(arr1[i]>arr2[i]){
                s.push(arr1[i]);
            }else if(arr1[i]<arr2[i]){
                 s.push(arr2[i]);

            }


        }
    }

 

    
    public static void main(String[] args) {

        stackb stock = new stackb();
        Stack<Integer>s=new Stack<>();
        Stack<Integer>n=new Stack<>();
       /*  s.push(1);
        n.push(2);
        s.push(3);
        n.push(4);
        s.push(5);
        n.push(6);
        s.push(7);
        n.push(8);
        s.push(9);
        n.push(10);
        s.push(11);
        n.push(12);
        s.push(13);*/

        int arr1 []= {1,3,5,7,9,11,13};
        int arr2[]={2,4,6,8,10,12};

        stock.sorted(arr1, arr2);

        

        System.out.println("s node :");
        print(s);
        System.out.println("n node :");
        print(n);

         
        
        
       

       

    }
}

