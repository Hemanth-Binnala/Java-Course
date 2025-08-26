import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

class CollectionPrac{
    public static void main(String[] args) {
        Collection<Integer> nums = new ArrayList<Integer>();
        nums.add(23);
        nums.add(24);
        nums.add(25);
        nums.add(26);
        System.out.println(nums);
        for(int n : nums){
            System.out.println(n);
        }

        List<Integer> num1 = new ArrayList<Integer>();
        num1.add(1);
        num1.add(2);
        num1.add(3);

        System.out.println(num1.indexOf(2));
        System.out.println(num1.get(2));
    }
}