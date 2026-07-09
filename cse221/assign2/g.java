package cse221.assign2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class g {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        int[] arr = new int[n];

        st = new StringTokenizer(br.readLine());
        
        long maxele = 0;
        long Sum = 0;
        
        for (int i = 0; i < n; i++) {

            arr[i] = Integer.parseInt(st.nextToken());

            if (arr[i] >maxele) {

                 maxele = arr[i];
            }
               Sum += arr[i];
        }
        
    
        long left = maxele;
        long right = Sum;
        long best = Sum;
        
        while (left<= right) {

             long mid = left + (right - left) / 2;
            
            if (isValid(arr, k, mid)) {

            
                best = mid;
                
                right = mid - 1;

            } else {
            

                left = mid + 1;
            }
        }
        
        System.out.println(best);
    }
    

    public  static boolean isValid(int[] arr, int k, long maxSum) {

        int reqsub = 1;
        long currsub = 0;
        
        for (int i = 0; i < arr.length; i++) {
            
             if (currsub + arr[i] > maxSum) {
                 reqsub++;
                 currsub = arr[i]; 
                
                if (reqsub > k) {
                    return false;
                }
            } 
            else {
                currsub += arr[i];
            }
        }
        return true;


    }




}
