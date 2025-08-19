class Mobile{
    String brand;
    int price;
    static String name;
    static{                    // STATIC BLOCK
        name = "jack";
        System.out.println("I am static");
    }
    public Mobile(){           // CONSTRUCTOR
       brand = "";
       price = 2000;
       System.out.println("I am constructor");
    }

    public void show(){
        System.out.println(brand + " : " + price + " : "+ name);
    }

}


public class StaticBlock {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "capetown";
        m1.show();
        Mobile m2 = new Mobile();          //////////////    HERE YOU CAN SEE THOUGH THE OBJECT IS CALLED TWICE THE STATIC BLOCK IS EXECUTED ONLY ONCE WHEREAS CONSTRUCOR IS EXECUTED TWICE.
        // Class.forName("Mobile");        ////////// if we dont call objects then static block wont b executed. so if you want execute static block without objects then use this
    }
}
