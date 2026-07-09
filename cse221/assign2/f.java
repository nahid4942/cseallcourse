package cse221.assign2;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class f {
    public static void main(String[] args) throws IOException {

        
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));

        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int q = Integer.parseInt(st.nextToken());
        
        int[] arr = new int[n];

        st =new StringTokenizer(br.readLine());

        for (int i = 0;i < n;i++) {

            arr[i] = Integer.parseInt(st.nextToken());

        }
        
        
        for (int i = 0; i< q; i++) {

            st =new StringTokenizer(br.readLine());

            int x = Integer.parseInt(st.nextToken());

            int y = Integer.parseInt(st.nextToken());
            
            
            int count = upperBound(arr, y) - lowerBound(arr, x);
            out.println(count);
        }
        
        
        out.flush();
    }
    
    
    public static int lowerBound(int[] arr, int tar) {

        int left = 0;

        int right = arr.length;
        
        while (left< right) {

            int mid = left + (right - left) / 2;
            if (arr[mid] >= tar) {
                right = mid;
            } else {

                left = mid + 1;
            }
        }

        return left;
    }
    
    
    public  static int upperBound(int[] arr, int tar) {

        int left = 0;
        int right = arr.length;
        
        while (left < right) {

            int mid = left + (right - left) / 2;

            if (arr[mid] > tar) {

                right = mid; 
            } else {

                left = mid + 1;
            }
        }

        return left;
    }




}