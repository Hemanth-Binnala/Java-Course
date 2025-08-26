public class Throw {
   public static void main(String[] args) {
    int i = 20;
    try{
        int j = i/22;
        if(j == 0){
            throw new ArithmeticException("Hi jack");
        }
        }
    
        catch(ArithmeticException e){
            System.out.println("this is the default value" + e);
    }
   } 
}
