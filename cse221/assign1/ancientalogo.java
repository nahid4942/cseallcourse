import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

      
        
        int n = sc.nextInt();
        int[] arr = new int[n];
        
        for (int i = 0 ; i< n; i++) {

         arr[i] = sc.nextInt();
        }
        
        boolean change = true;
        
    
       
       while (change) {

            change = false;
            
            for (int i = 0 ; i < n - 1 ; i++ ) {


            boolean same_Parity = (arr[i] % 2) == (arr[i + 1] % 2);
                
                
                boolean out_Order = arr[i]> arr[i + 1];
                
                if (same_Parity &&  out_Order) {
                    
                int temp = arr[i];

                     arr[i] = arr[i + 1];
                    arr[i + 1] = temp;
                    
                    
                    change = true;
                }

            }



        }
        for(int i =0 ;i<n ;i++){
            System.out.println(arr[i] + " ");
        }
        System.out.println(" ");
        
     sc.close();
    }


}