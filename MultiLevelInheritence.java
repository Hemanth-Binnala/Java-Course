class Calc{
    public int add(int a , int b){
            return a+b;
    }
    public int sub(int a , int b){
            return a-b;
    }
}

class AdvCalc extends Calc{
    public int mul(int a , int b){
            return a*b;
    }
    public int div(int a , int b){
            return a/b;
    }
}

class SciCalc extends AdvCalc{
    public double power(double a, double b){
        return Math.pow( a, b);
    }
}

class MultiLevelInheritence{
    public static void main(String[] args) {
        SciCalc c = new SciCalc();
        int r1 = c.add(4, 3);
        int r2 = c.sub(4, 3);
        int r3 = c.mul(4, 3);
        int r4 = c.div(4, 3);
        double r5 = c.power(4, 3);
        System.out.println(r1 + " : " + r2 + " : " + r3 + " : " + r4 + " : " + r5);

    }
}



