public class Wrapper {
    public static void main(String[] args) {
        int num = 7;
        Integer num1 = new Integer(num);     // BOXING
        System.out.println(num1);

        int num2 = 77;
        Integer num3 = num2;     // AUTO-BOXING
        System.out.println(num3);

        int num4 = num3.intValue();  // UNBOXING
        System.out.println(num4);

        int num5 = num3;               // AUTO-UNBOXING
        System.out.println(num5);  

        String str = "12";
        int num6 = Integer.parseInt(str);
        System.out.println(num6*4);
    }   
}
