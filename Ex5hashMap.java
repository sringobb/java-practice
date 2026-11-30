import java.util.HashMap;
import java.util.Map;
class Ex5hashMap{
    public static void main(String[] args){
        Map<String, Integer> marks = new HashMap<>();

        // Add key-value pairs
        marks.put("Java", 90);
        marks.put("Python", 85);
        marks.put("C++", 80);

        // Retrieve value using a key
        System.out.println("Java Marks: " + marks.get("Java"));
        System.out.println("Total Subjects: " + marks.size());
    }
}