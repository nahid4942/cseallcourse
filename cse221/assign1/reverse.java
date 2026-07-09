import java.util.Scanner;

public class reverse { 
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        

        int n = sc.nextInt();

        int[] arr = new int[n];

        for (int i = 0; i < n; i++) {

            arr[i] = sc.nextInt();
        }

        
        int[][] moves = new int[n][2];
        int count = 0;

        for (int i = 0; i < n; i++) {
            
            boolean swapped = false; 
            
            for (int j = 0; j < n - 2; j++) {
                
                if (arr[j] > arr[j + 2]) {
                
                    int temp1 = arr[j];
                    arr[j] = arr[j + 2];
                    arr[j + 2] = temp1;

                    
                    moves[count][0] = j +1; 

                    moves[count][1] = j +3;

                    count++;
                    
                    swapped = true;
                }
            }
            
           
        }

        boolean is_sorted = true;
        for (int i = 0; i < n - 1; i++) {
            if (arr[i] > arr[i + 1]) {
                is_sorted = false;
                break;
            }
        }

        if (is_sorted) {

            System.out.println("YES");

            System.out.println(count);
            
        
        for (int i = 0; i < count; i++) {


                System.out.println(moves[i][0] + " " +moves[i][1]);
            }
            
        } else {


            System.out.println("NO");
        }

        sc.close();


    }



}