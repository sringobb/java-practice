import java.util.TreeMap;
import java.util.Map;
class Ex6TreeMap{
    public static void main(String[] args){
        Map<Integer, String> map = new TreeMap<>();

        // Add entries
        map.put(1, "Geeks");
        map.put(2, "Geeks");
        map.put(3, "Geeks");
        System.out.println("Initial Map: " + map);

        // Update an existing entry
        map.put(2, "For");
        System.out.println("Updated Map: " + map);

        // Remove an entry
        map.remove(3);
        System.out.println("After Removal: " + map);
    }
}