import java.util.HashSet;

public class Ex3HashSet {
    public static void main(String[] args){
        HashSet<String> emails = new HashSet<>();
            emails.add("a@cisco.com");
            emails.add("b@cisco.com");
            emails.add("a@cisco.com");
            System.out.println(emails);
            System.out.println("Size: " + emails.size());
            System.out.println("Has b@cisco.com? " + emails.contains("b@cisco.com"));
    }    
}
