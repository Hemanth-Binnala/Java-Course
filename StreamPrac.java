import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamPrac {
    public static void main(String[] args) {
        
        List<Integer> nums = Arrays.asList(4,5,6,7,8,2);

        Stream<Integer> s1 = nums.stream();
        System.out.println(s1);

        Stream<Integer> s2 = s1.filter(n -> n%2==0);
        System.out.println(s2);

        Stream<Integer> s3 = s2.map(n -> n*2);
        System.out.println(s3);

        int result = s3.reduce(0,(c,e) -> c+e);
        System.out.println(result);


        int sai = nums.stream()
                    .filter(n->n%2==0)
                    .map(n->n*2)
                    .reduce(0,(c,e) -> c+e);

        System.out.println(sai);
    }
}
