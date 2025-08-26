class A{
    public void show1(){
        System.out.println("in A show");
    }
}

class B extends A{
    public void show2(){
        System.out.println("in B show");
    }
}


public class UpanddownCasting {
    public static void main(String[] args) {
        
        A obj = new B();                     ///////////////////// UPCASTING
        obj.show1();

        B obj1 = (B) obj;                   ///////////////////// DOWNCASTING      - REFER TO TYPECASTING FOR MORE UNDERSTANDING.
        obj1.show2();

    }
}
