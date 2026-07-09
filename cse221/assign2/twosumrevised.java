
 import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;
 

public class twosumrevised {
   
    public static void main(String[] args) throws IOException {

        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        StringTokenizer st = new StringTokenizer(br.readLine());
        
        int n = Integer.parseInt(st.nextToken());
        int m =  Integer.parseInt(st.nextToken());
        

        long k =  Long.parseLong(st.nextToken());
        
        long[] a = new  long[n];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < n; i++) {

            a[i]= Long.parseLong(st.nextToken());
        }
        
        long[] b = new long[m];

        

        for (int i = 0; i < m; i++) {
            b[i] = Long.parseLong(st.nextToken());
        }
        
        
        int A = 0;
        int B = m - 1;
        
        
        long mindiff = Long.MAX_VALUE;
        int I = -1;
        int J = -1;
        
        
        while (A < n && B >= 0 ) {

            long Sum = a[A] +  b[B] ;
            long diff =  Math.abs(Sum - k);
            
        
            if (diff < mindiff) {

                mindiff = diff;
                I = A + 1; 
                J = B + 1;

            }
            
            
            if (Sum == k) {

                break;
            } 

            else if (Sum < k) {

                A++;
                break;

            } 
        
            else {
                B--;
                break;

            }
        }
        
        
        System.out.println(I + " " + J);
    }


}



    

