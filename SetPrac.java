import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

public class SetPrac {
    public static void main(String[] args) {
        Set<Integer> nums = new HashSet<Integer>();   // GIVES THE UNIQUE VALUES
        nums.add(23);
        nums.add(61);
        nums.add(78);
        nums.add(93);

        System.out.println(nums);

        for(int n : nums){
            System.out.println(n);
        }

        Set<Integer> nums1 = new TreeSet<Integer>();   // GIVES THE SORTED UNIQUE VALUES
        nums1.add(23);
        nums1.add(61);
        nums1.add(78);
        nums1.add(93);

        System.out.println(nums1);

        for(int n : nums1){
            System.out.println(n);
        }
        Iterator<Integer> values = nums.iterator();

        System.out.println(values);
        System.out.println("sai");
        System.out.println(values.next());

        while(values.hasNext()){
            System.out.println(values.next());
        }
    }
}
