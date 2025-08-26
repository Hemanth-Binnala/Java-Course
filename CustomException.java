class SaiException extends Exception{
    public SaiException(String string){
        super(string);
    }
}


public class CustomException {
   public static void main(String[] args) {
    int i = 20;
    try{
        int j = i/22;
        if(j == 0){
            throw new SaiException("Hi jack");
        }
        }
    
        catch(SaiException e){
            System.out.println("this is the default value" + e);
    }
   } 
}

