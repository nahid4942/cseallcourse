package cse221.assign1;
import java.util.Scanner;

public class oddoreven {

    public static void main(String[] args) {
        Scanner sc  = new Scanner(System.in);
        
        int x = sc.nextInt();

        for(int i = 0 ; i<x;i++){
        int y = sc.nextInt(); 
        if(y%2==0){
        System.out.println(y +" is an Even number.");
        }
        else{
        System.out.println(y +" is an Odd number.");
        } 
        
    }
      sc.close();
    }
    
}
