@FunctionalInterface                // FUNCTIONAL INTERFACE
interface A {
    int show(int i,int j);
    // void config();               UNCOMMENT IT TO SEE HOW ANNOTATION WORK
}



public class LambdaReturn {
    public static void main(String[] args) {
        A obj = (i,j) -> { return i+j;};
        int result = obj.show(3,4);
        System.out.println(result);
    }
}
