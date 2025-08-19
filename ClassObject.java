class calc {
    public int add(int n1,int n2){
        return n1+n2;
    }
}

class ClassObject {

    public static void main(strings[] args) {
        int num1 = 4, num2 = 3;

        calc c = new calc();  // calc is reference variable

        int r = c.add(num1,num2);
        System.out.println(r);
    }
    
}
