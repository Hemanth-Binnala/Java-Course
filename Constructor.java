class Human{
    private int age;
    private String name;

    public Human(){      ///////////CONSTRUCOR NAME SHOULD BE SAME AS CLASS NAME AND IT DOESN'T HAVE ANY RETURN TYPE.
        age = 12;
        name = "kaki";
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

public class Constructor {
    public static void main(String[] args) {
        Human h1 = new Human();
        System.out.println(h1.getname() + " : " + h1.getAge());
        // h1.setname("jack");
        // h1.setAge(24);

        
    }
}
