class Laptop{
    String name;
    int price;
    public String toString(){
        return "HEy";
    }
}


public class objectClass {
    public static void main(String[] args) {
        Laptop l1 = new Laptop();
        l1.name = "Dell";
        l1.price = 30000;
        System.out.println(l1);
        System.out.println(l1.toString()); ////////////// try without customized method aalso. the default method will be overridden by the customized one.
    }
}
