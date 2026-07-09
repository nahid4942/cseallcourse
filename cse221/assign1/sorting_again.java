package cse221.assign1;
import java.util.*;

public class sorting_again {


    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
       

        int t = sc.nextInt();
        

        for(int c = 0 ; c<t ;c++) {


            int n = sc.nextInt();
            
            int[] ids = new int[n];

            int[] marks = new int[n];

            
            for (int i = 0; i < n; i++) {

                ids[i] = sc.nextInt();


            }
            
            
            for (int i = 0; i < n; i++) {

                marks[i] =sc.nextInt();


            }

             int swaps = 0;

            
            for (int i = 0; i< ids.length - 1; i++) {

             int best_index = i;

            
                for (int j = i + 1;j < ids.length; j++) {

                
                    if (marks[j]> marks[best_index]) {


                        best_index = j;

                    } 
                
                    else if ( marks[j] == marks[best_index]  &&  ids[j] < ids[best_index] ) {

                        best_index = j;


                    } 
                }

                
                
                    
                if(best_index != i){
                    
                    int temp1 = marks[i];
                    marks[i] = marks[best_index];

                    marks[best_index] = temp1;
                    
                    
                    int temp2 = ids[i];
                    ids[i] = ids[best_index];

                    ids[best_index] = temp2;
                    
                
                    swaps++;
                }
            }

            
            System.out.println("Minimum swaps: "+ swaps);


            for (int i = 0; i < n; i++) {

                System.out.println("ID: "+ids[i]+" Mark: " + marks[i]);



            }
        }
        
       
        sc.close();


    }



}
    

