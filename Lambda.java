@FunctionalInterface                // FUNCTIONAL INTERFACE
interface A {
    void show();
    // void config();               UNCOMMENT IT TO SEE HOW ANNOTATION WORK
}



public class Lambda {
    public static void main(String[] args) {
        A obj = () -> { System.out.println("i am show");};
        obj.show();
    }
}
