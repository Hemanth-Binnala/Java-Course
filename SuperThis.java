class A{
    public A(){
        super();
        System.out.println("in A");
    }
    public A(int n){
        super();
        System.out.println("in A int");
    }
}

class B extends A{
    public B(){
        // super();
        super();
        System.out.println("in B");
    }
    public B(int n){
        // super();
        // super(n);
        // super();                 ///////// "SUPER" EXECUTES THE CONSTRUCTOR OF THE SUPER CLASS 
        this();                     ///////// "THIS" EXECUTES THE CONSTRUCTOR OF THE SAME CLASS
        System.out.println("in B int");
    }
}



public class SuperThis {
    public static void main(String[] args) {
        // B b1 = new B();
         B b1 = new B(5);
    }
}
