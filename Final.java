
// final class A {                        ///////////// FINAL CLASS : OTHER CLASSES CANNOT INHERIT THE FINAL CLASS METHODS.
class A {
   final public void show(){
        System.out.println("sai");
    }
}

class B extends A {
    // public void show(){  //////////////// FINAL METHOD : METHODS CANNOT BE OVERRIDDEN
    //     System.out.println("sai");
    // }
}


public class Final {
    public static void main(String[] args) {
        final int num = 9;                                 //////////////FINAL VARIABLE
        // num = 9;                                           ///////////// won't work 
    }
}
