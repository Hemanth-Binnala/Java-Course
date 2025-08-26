class A{
    public void show(){
        System.out.println("A show");
    }
    public void config(){
        System.out.println("A config");
    }
}

class B extends A{
    public void show(){
        System.out.println("B show");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        B b1 = new B();
        b1.show();
        b1.config();
    }
}
