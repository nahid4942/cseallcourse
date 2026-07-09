package cse221.assign1;

import java.util.Scanner;

public class calculator {
    
    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        
        int x = sc.nextInt();

        for(int i = 0 ; i<x;i++){
        
        String t = sc.next();      
        long a = sc.nextLong();
        String op = sc.next();     
        long b = sc.nextLong();
        
        if(op.equals("+")){
            System.out.println(a+b);
        }else if(op.equals("-")){
            System.out.println(a-b);
        }else if(op.equals("/")){
            double c = (double)a/b;
            System.out.println(c);
        }else if(op.equals("*")){
            System.out.println(a*b);
        }else if(op.equals("^")){
            System.out.println(a^b);
        }else if(op.equals(">>")){
            System.out.println(a>>b);
        }
        else if(op.equals("<<")){
            System.out.println(a<<b);
        }
        else if(op.equals("%")){
            
            System.out.println(a%b);
            
        }else if(op.equals("&")){
            System.out.println(a&b);
        }
        else if(op.equals("|")){
            System.out.println(a|b);
        }


        
    }
      sc.close();
    }
    
}
