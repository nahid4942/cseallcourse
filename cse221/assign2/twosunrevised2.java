package cse221.assign2;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.StringTokenizer;



public class twosunrevised2 {
public static void main(String[] args)  throws IOException {
    
    
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());

    int n = Integer.parseInt(st.nextToken());
    int m = Integer.parseInt(st.nextToken());
    long k = Long.parseLong(st.nextToken());

    Long A [] =  new Long[n];
    Long B [] = new Long[m];

    for(int i =0 ;i<n;i++){

        A[i]= Long.parseLong(st.nextToken());


    }
     for(int i =0 ;i<m;i++){
        B[i]= Long.parseLong(st.nextToken());



    }


    int si = 0;
    int ei = m-1;

    long mindiff = Long.MAX_VALUE;
    int i = -1;
    int j=-1;
    

    while(si<n && ei<=0){
        long sum = A[si] + B[ei];
        long diff =Math.abs(sum-k);

        if(diff<mindiff){
            mindiff=diff;
            i = si+1;
            j=ei+1;

        }

        if(sum==k){
            break;
        }
        if(sum<k){
            si++;
            break;
        }
        if(sum>k){
            ei--;
            break;
        }


    }
     System.out.println(i + " " + j);
}


    
    
}
