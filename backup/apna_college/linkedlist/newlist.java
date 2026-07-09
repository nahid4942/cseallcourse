public class newlist {
    public static Node head;
    public static Node tail;
    public static int size;

    public static void addfirst(int var0) {
      if (head == null) {
         Node var2 = new Node(var0);
         ++size;
         head = var2;
         tail = var2;
      } else {
         Node var1 = new Node(var0);
         ++size;
         var1.next = head;
         head = var1;
      }
   }

   public static void main(String[] args) {
       System.out.println("hello,world");
   }


    
}
