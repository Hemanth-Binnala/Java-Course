class Mobile{
    String brand;
    int price;
    static String name;

    public void show(){
        System.out.println(brand + " : " + name );
    }
    public static void show1(Mobile obj){
        System.out.println(obj.brand + " : " + obj.price + ":" + name );
    }
}

public class StaticMethod {
    public static void main(String[] args) {
        Mobile m1 = new Mobile();
        m1.brand = "Apple";
        m1.price = 32134;
        Mobile.name = "ios"; // static keyword 

        Mobile m2 = new Mobile();
        m2.brand = "samsung";
        m2.price = 2134;
        Mobile.name = "andriod";

        Mobile.name = "captain"; // for all the objects this name will be shared irrespective of what we ahve given.

        m1.show();
        m2.show();
        Mobile.show1(m1);


    }
}
