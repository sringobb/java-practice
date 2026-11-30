
import java.util.LinkedHashMap;

public class Ex7LinkedHashMap{
    
    public static void main(String[] args){
        
        // Create a LinkedHashMap of Strings (keys) and Integers (values)
        LinkedHashMap<String, Integer> lhm = new LinkedHashMap<>();
        
        // Adding key-value pairs
        lhm.put("Apple", 50);
        lhm.put("Banana", 30);
        lhm.put("Mango", 70);
        lhm.put("Orange", 40);
        
        // Displaying the LinkedHashMap
        System.out.println("LinkedHashMap: " + lhm);
    }
}