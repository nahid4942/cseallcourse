//Assignment Task (must Submit)
// Complete the sumOfLeaves method
public class Task5 {

    //===================================TASK#5======================
    // This method takes only one parameter
    // it is root of the given tree
    // You can use extra helper private static methods as per need
    public static Integer mirrorSum( BSTNode root ){

        if (root == null) {

            return 0;
        }

        int res = helper(root.left, root.right);
        return res;


        
    }

    
    public static int helper(BSTNode left, BSTNode right) {

        if (left ==null  || right== null) {

            return 0;

        }

        int p_Sum = left.elem + right.elem;

        int inner_sum = helper (left.left , right.right );

        int outer_sum = helper(left.right , right.left );


        return p_Sum + inner_sum + outer_sum;
    }



}
