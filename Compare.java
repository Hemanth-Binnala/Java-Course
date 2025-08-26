// COMPARABLE VS COMPORATOR

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Student{
    int age;
    String name;
    
    public Student(int age, String name){
        this.age = age;
        this.name = name;
    }

    public String toString(){
        return "Student [age=" + age + ", name=" + name + "]"; 
    }
}

public class Compare {

    public static void main(String[] args) {

        Comparator<Student> com = new Comparator<>(){
            public int compare(Student i, Student j){
                if(i.age > j.age)
                    return 1;
                else
                    return -1;
            }
        };
         List<Student> nums = new ArrayList<>();
         nums.add(new Student(21,"sai"));
        nums.add(new Student(34,"nikhil"));
        nums.add(new Student(27,"sandhya"));
        nums.add(new Student(29,"kavya")); 

        System.out.println(nums);

        for(Student s : nums){
            System.out.println(s);
        }

        Collections.sort(nums, com);
        for(Student s : nums){
            System.out.println(s);
        }
    }
    
  
}
