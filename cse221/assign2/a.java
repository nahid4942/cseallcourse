package cse221.assign2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class a {
    public static void main(String[] args) throws IOException {
        
        BufferedReader br =new BufferedReader(new InputStreamReader(System.in));
        
       
        StringTokenizer st =new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int s = Integer.parseInt(st.nextToken());
        
        
        int[] arr = new  int[n];

        st =new StringTokenizer(br.readLine());

        for (int i = 0;  i < n;i++) {

            arr[i] = Integer.parseInt(st.nextToken());

        }
        
        
        int left = 0;
        int right = n - 1;
        boolean found= false;
        
    
        while (left <right) {
            int currentSum = arr[left] +  arr[right];
            
            if (currentSum == s) {
            
                System.out.println((left + 1) + " " + (right + 1));
                found = true;
                break;
            } 
            else if (currentSum < s) {
                

                 left++;
            } 
            else {
            
                 right--;
            }

        }
        
        
        if (!found) {

            System.out.println("-1");
        }

    }




}