class Student{
    int roll;
    strings name;
    int marks;
}

class ArrayObject {
    public static void main(strings[] args) {
        Student s1 = new Student();
        s1.name = "jack";
        s1.marks = 98;
        s1.roll =23;

        Student s2 = new Student();
        s2.name = "jack sparrow";
        s2.marks = 88;
        s2.roll =12;

        Student s3 = new Student();
        s3.name = "sai";
        s3.marks = 78;
        s3.roll =2;

        Student students[] = new Student[3];
        students[0] = s1;
        students[1] = s2;
        students[2] = s3;

        for(int i=0;i<students.length;i++){
            System.out.println(students[i].name + " " + students[i].marks);
        }
    }
}
