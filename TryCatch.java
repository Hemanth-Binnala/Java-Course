


public class TryCatch {
    public static void main(String[] args) {
        int i = 0;
        int j = 0;
        String s = null;

        int nums[] = new int[5];
        try{
            j = 18/i;
            System.out.println(nums[5]);
            System.out.println(s.length());
            // j = 18/2;
        }
        catch(ArithmeticException e){
            System.out.println("Arthematic Exceptoipn");
        }
        catch(ArrayIndexOutOfBoundsException e){
            System.out.println("Array Exceptoipn");
        }
        catch(Exception e){
            System.out.println("something went wrong");
        }

        System.out.println(j);
        System.out.println("bye");
    }
}
