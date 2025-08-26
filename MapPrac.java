import java.util.HashMap;
import java.util.Map;

public class MapPrac {
   public static void main(String[] args) {
    
    Map<String, Integer> Students = new HashMap<String, Integer>();
    Students.put("sai",98);
    Students.put("kavya",67);
    Students.put("sandhya",58);
    Students.put("nikhil",48);
    Students.put("sai",99);

    System.out.println(Students);
    System.out.println(Students.keySet());
    System.out.println(Students.get("sai"));

    for(String key : Students.keySet()){
        System.out.println(key + ":" + Students.get(key));
    }
   } 
}
