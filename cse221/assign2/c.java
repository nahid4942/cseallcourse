package cse221.assign2;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.util.StringTokenizer;

public class c {
    public static void main(String[] args) throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
      
        PrintWriter out = new PrintWriter(new BufferedOutputStream(System.out));
        
        
        int n = Integer.parseInt(br.readLine().trim());

        int[] a =new int[n];

        StringTokenizer st = new StringTokenizer(br.readLine());

        for (int i = 0;i < n;i++) {

            a[i] = Integer.parseInt(st.nextToken());

        }
        
        
        int m = Integer.parseInt(br.readLine());

        int[] b = new int[m];

        st = new StringTokenizer(br.readLine());

        for (int i = 0; i < m; i++) {

            b[i] = Integer.parseInt(st.nextToken());
        }
        
        
        int A = 0;
        int B = 0;
        
        
        while (A < n && B < m) {
            if (a[A] <= b[B]) {
                out.print(a[A]  + " ");
                  A++;
            } 
            else {
                out.print(b[B] + " ");
                 B++;
            }
        }
        
        
        while (A< n) {
            out.print(a[A] + " ");

            A++;
        }
        
        
        while (B< m) {

            out.print(b[B] + " ");

            B++;
        }
        
        
        out.println();
        
       
        out.flush(); 
    }
}
