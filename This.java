class Human{
    private int age;
    private String name;

    public int getAge(){
        return age;
    }
    public String getname(){
        return name;
    }
    public void setAge(int age){
        this.age = age;
    }
    public void setname(String name){
        this.name = name;
    }


}

public class This {
    public static void main(String[] args) {
        Human h1 = new Human();
        h1.setname("jack");
        h1.setAge(24);

        System.out.println(h1.getname() + " : " + h1.getAge());
    }
}
