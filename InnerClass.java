class A{
    int a;
    public void show(){
        System.out.println("in A show");
    }

    class B{
        public void config(){
            System.out.println("in B config");
        }
    }

    static class C{
        public void jack(){
            System.out.println("in C jack");
        }
    }
}

public class InnerClass {
    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        A.B obj1 = obj.new B();     // TO ACCESS THE INNER CLASS METHODS
        obj1.config();  

        A.C obj2 = new A.C();      // TO ACCESS THE INNER STATIC CLASS METHOD
        obj2.jack();

    }
}
