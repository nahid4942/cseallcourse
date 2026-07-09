public class database{
    public class  Node {
        int id;
        int age;
        String name ;
        int salary;
        Node left;
        Node right;

        public Node(){}
        public Node (String name ,int id ,int age, int salary){
            this.name=name;
            this.id=id;
            this.age=age;
            this.salary=salary;
            this.left=null;
            this.right=null;

        }


    }

    public static void print(){
        
        System.out.println("name :" + name);
        System.out.println("id:" + id);
        System.out.println("age :"+age);
         System.out.println("salary:");


    }
    public static void addtofirst( String name ,, int age , int slary  ){
        Node newnode = new Node(name,id,age,slary);
    }

    public static void main(String[] args) {
        database tree = new database();
        
        
    }

    
}