package collection.assignment;
import java.util.ArrayList;
public class q1 {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("A");
        students.add("B");
        students.add("C");
        students.add("D");
        students.add("E");

        System.out.println("Initial list: " + students);
        System.out.println("Student at index 2: " + students.get(2));

        students.set(1, "F");
        System.out.println("After set" + students);

        System.out.println("Contains 'A'? " + students.contains("A"));
        System.out.println("Contains 'V'? " + students.contains("V"));

        students.remove("D");
        System.out.println("After removing '': " + students);
        System.out.println("Current size of list: " + students.size());
    }
}

