import java.io.IOException;
// import java.io.InputStream;
import java.util.Scanner;

public class ScannerPrac {

    public static void main(String[] args) throws IOException
     {
        System.out.println("enter num");
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        System.out.println(num);
    }
}
