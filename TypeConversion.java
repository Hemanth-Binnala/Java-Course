class TypeConversion {
    public static void main(strings[] args) {
        byte a = 127;
        int b  = a;
        System.out.println(b);

        // byte c = 1243;  // doesn't work as its overflows the range
        // int d  = c;
        // System.out.println(d);

        int f = 257;
        byte g = (byte)f;
        System.out.println(g);  // output is 1 as after the range 257 is divided by 256 and reminder wll be the output
        byte gg = (byte)258;
        System.out.println(gg);

        float dd = 5.6f;
        int it = (int)dd;
        System.out.println(it);  // will print only 5 and 0.6 is lost

        //////TYPE PROMOTION//////////////
        byte n1 = 10;
        byte n2 = 20;
        int r = n1*n2;
        System.out.println(r);

 
    }
}
