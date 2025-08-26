interface Computer{
    void code();
}

class Laptop implements Computer{
    public void code(){
        System.err.println("laptop");
    }
}

class Desktop implements Computer{
    public void code(){
        System.err.println("deskop");
    }
}

class Developer{
    public void devapp(Computer comp){
        comp.code();
    }
}

public class InterfaceEg {
    public static void main(String[] args) {
        Computer lap = new Laptop();
        Computer desk = new Desktop();

        Developer sai = new Developer();
        sai.devapp(desk);
        //  sai.devapp(desk);
    }
}
