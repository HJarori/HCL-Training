package collection.assignment;
import java.util.LinkedList;
public class q3 {
    public static void main(String[] args) {
        LinkedList<Integer> numbers = new LinkedList<>();
        numbers.add(10);
        numbers.add(20);
        numbers.add(30);
        numbers.add(40);
        numbers.add(50);

        System.out.println("Initial LinkedList: " + numbers);

        numbers.addFirst(5);
        numbers.addLast(60);
        System.out.println("After addFirst(5) and addLast(60): " + numbers);

        System.out.println("First element (getFirst()): " + numbers.getFirst());
        System.out.println("Last element (getLast()): " + numbers.getLast());

        int removedFirst = numbers.removeFirst();
        int removedLast = numbers.removeLast();
        System.out.println("Removed first: " + removedFirst + ", Removed last: " + removedLast);
        System.out.println("LinkedList after removals: " + numbers);
    }
}

