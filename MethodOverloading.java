class Calculator{
    public int add(int a,int b,int c){
        return a+b+c;
    }
    public int add(int a,int b){
        return a+b;
    }
    public double add(double a,int b,int c){
        return a+b+c;
    }
}

class MethodOverloading {
    public static void main(strings[] args) {
        Calculator c = new Calculator();
        int r = c.add(5,4);
        int s = c.add(4,5,6);
        double q = c.add(5.6,7,8);

        System.out.println(r);
        System.out.println(q);
        System.out.println(s);

    }
}
