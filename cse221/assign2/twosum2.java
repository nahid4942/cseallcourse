package cse221.assign2;
import java.util.Scanner;

public class twosum2 {

    public static void main(String[] args) {

     Scanner sc = new Scanner(System.in);

     int n = sc.nextInt();
     int S = sc.nextInt();
     int arr[]=new int[n];

     for(int i = 0 ; i<n-1 ;i++)
        {
    
           arr [i] = sc.nextInt(); 

        }

        int left = 0;
        int right =n-1;
        boolean found = false;
        

     while(left<right){
        int sum = arr[left]+arr[right];

        if(sum==S){
           System.out.println((left + 1) + " " + (right + 1));
               found = true;
               break;
        }
        else if(sum<S){

            left++;
        }else if(sum>S){
            right--;
        }

     }

     sc.close();


        
    }

  


    


}
