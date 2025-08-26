class Human{
    private int age;
    private String name;

    public Human(){      ///////////CONSTRUCOR NAME SHOULD BE SAME AS CLASS NAME AND IT DOESN'T HAVE ANY RETURN TYPE.
        age = 12;
        name = "kaki";
    }

    public Human(int age, String name){     
        this.age = age;
        this.name = name;
    }
     public Human(String name){     
        this.age = 13;
        this.name = name;
    }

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

public class Paramconstructor {
    public static void main(String[] args) {
        Human h1 = new Human();
        System.out.println(h1.getname() + " : " + h1.getAge());
        Human h2 = new Human(18,"ram");
        System.out.println(h2.getname() + " : " + h2.getAge());
        Human h3 = new Human("kohli");
        System.out.println(h3.getname() + " : " + h3.getAge());
        // h1.setname("jack");
        // h1.setAge(24);

        
    }
}
