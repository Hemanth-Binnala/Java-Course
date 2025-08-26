abstract class Car{                                   // ABSTRACT CLASS
    public abstract void drive();                    // ABSTRACT METHOD
    public void playMusic(){
        System.out.println("playing music");
    } 
}

class Wagnor extends Car{                               // CONCRETE CLASS
    public void drive(){
        System.out.println("Driving");
    }
}


public class Abstract {
    public static void main(String[] args) {
        Car obj = new Wagnor();
        obj.drive();
        obj.playMusic();
    }
}
