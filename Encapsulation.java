class Human{
    private int age;
    private String name;

    public int getAge(){
        return age;
    }
    public String getname(){
        return name;
    }
    public void setAge(int a){
        age = a;
    }
    public void setname(String n){
        name = n;
    }


}

public class Encapsulation {
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.setname("jack");
        h1.setAge(24);

        System.out.println(h1.getname() + " : " + h1.getAge());
    }
}
