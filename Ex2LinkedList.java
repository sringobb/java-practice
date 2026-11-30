import java.util.LinkedList;

public class Ex2LinkedList {
    public static void main(String[] args) {
        LinkedList<String> queue = new LinkedList<>();
        queue.add("Attendee1");
        queue.add("Attendee2");
        queue.addFirst("VIP");
        queue.add("Attendee3");
        System.out.println(queue);
        System.out.println("Removed: " + queue.removeFirst());
        System.out.println(queue);
    }

}
