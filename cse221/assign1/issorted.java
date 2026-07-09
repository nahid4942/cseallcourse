package cse221.assign1;
import java.util.Scanner;

public class issorted {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for(int i = 0 ; i<t;i++){
            int n = sc.nextInt();
            int arr [] = new int[n];

            for(int j =0 ; j < n ; j++){
                int x = sc.nextInt();
                arr[j]=x;
            }
            boolean sorted = true;

         for (int c = 0; c < n - 1; c++) {
                if (arr[c] > arr[c + 1]) {
                    sorted = false;
                    break;
                    
                }
            }
            if (sorted) {
                System.out.println(" YES ");
            }
             else  {

                System.out.println(" NO ");
            }
        }
        
        sc.close();
        }
        
        
    }

    

