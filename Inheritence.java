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

class Inheritence{
    public static void main(String[] args) {
        AdvCalc c = new AdvCalc();
        int r1 = c.add(4, 3);
        int r2 = c.sub(4, 3);
        int r3 = c.mul(4, 3);
        int r4 = c.div(4, 3);
        System.out.println(r1 + " : " + r2 + " : " + r3 + " : " + r4);

    }
}



