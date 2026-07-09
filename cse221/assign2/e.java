package cse221.assign2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;

public class e {
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int k = Integer.parseInt(st.nextToken());
        
        int[] arr = new int[n];

        st = new StringTokenizer(br.readLine());

        for (int i = 0;i < n;i++) {

            arr[i] = Integer.parseInt(st.nextToken());

        }
        
        
        int[] freq = new int[n + 1];
        
        int left = 0;
        int Count = 0;
        int maxlength = 0;
        
        
        for (int right = 0; right < n; right++) {

            
            if (freq[arr[right]] ==0) {

                Count++;
            }
            
            freq[arr[right]]++;
            
            
            while (Count >k && left <= right) {

                freq[arr[left]]--;
                
            
                if (freq[arr[left]] == 0) {
                    Count--;

                }

                left++;
            }
            
        
            int currlength = right - left + 1 ;
            maxlength = Math.max(maxlength, currlength);
        }
        
        System.out.println(maxlength);


    }



}