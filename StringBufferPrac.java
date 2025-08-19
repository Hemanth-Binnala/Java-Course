public class StringBufferPrac {

    public static void main(String[] args) {
        StringBuffer sb = new StringBuffer("Jack");
        System.out.println(sb.length());
        System.out.println(sb.capacity());
        System.out.println(sb.append("sparrow"));
        System.out.println(sb.deleteCharAt(2));
        System.out.println(sb.toString());
    }
}
