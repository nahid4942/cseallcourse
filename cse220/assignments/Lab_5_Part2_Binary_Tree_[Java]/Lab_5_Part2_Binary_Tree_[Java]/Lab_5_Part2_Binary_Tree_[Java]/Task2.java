//Before starting to work on this design the Tree in the Tester code 
// Complete the lowestCommonAncestor method
public class Task2 {

    //======================TASK#1======================
    // This method takes only 3 parameter first one is root
    // and second & third parameter are as 2 integers
    // You'll need to find the lowest common ancestor of them and return it
    public static Integer lowestCommonAncestor( BSTNode root, Integer x, Integer y ){
        
        BSTNode curr = root;

    while (curr != null) {

        if (x < curr.elem && y < curr.elem) {

            curr = curr.left;



        }
         else if (x > curr.elem  &&  y > curr.elem) {

            curr = curr.right;
        }

         else {
            return curr.elem;
        }


    } 



    return null;
    }
    //==================================================

}
