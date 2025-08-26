interface A  {
    int age = 44;
    String area = "HYd";

    void show();
    void config();
    
}

class B implements A{
    public void show(){
        System.out.println("show");
    }
    public void config(){
        System.out.println("config");
    }
}



public class Interface {
    public static void main(String[] args) {
        A obj;
        obj = new B();
        obj.show();
        obj.config();
        System.out.println(A.age);
    }
}
