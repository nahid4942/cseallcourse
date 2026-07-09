package cse221.assign2;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;


public class d {
 

    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        long k = Long.parseLong(st.nextToken());
        
        long[] arr = new long[n];

        st =new StringTokenizer(br.readLine());

        for (int i = 0;i < n;i++) {

            arr[i] = Long.parseLong(st.nextToken());

        }
        
        int left = 0;
        long Sum = 0;
        int maxlength = 0;
        int right =0;
        
        
        while ( right < n) {
            
            Sum =Sum+ arr[right];
            
            
            while (Sum> k && left <= right) {
                  Sum = Sum-arr[left];
                left++;
            }
            
           
            int currentLength =  right - left + 1;

            maxlength = Math.max(maxlength, currentLength);
            right++;
        }
        
        System.out.println(maxlength);
    }
}
    

