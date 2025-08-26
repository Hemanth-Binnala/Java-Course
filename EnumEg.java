enum Laptop{
    macbook(15000),dell(400),hp(453534),asus;

    private int price;

    private Laptop(){
        price = 1000;
    }
    private Laptop(int price){
        this.price =price;
    }

    public int getPrice(){
        return price;
    }
    public void setPrice(int price){
        this.price = price;
    }
}



public class EnumEg {
    public static void main(String[] args) {
        for(Laptop t : Laptop.values()){
            System.out.println(t + ":" + t.getPrice());
        }
    }
}
