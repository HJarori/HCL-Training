package collection.assignment;
 import java.util.HashSet;
import java.util.Set;
public class q2 {
    public static void main(String[] args) {
        Set<Integer> setA = new HashSet<>();
        setA.add(10);
        setA.add(20);
        setA.add(30);
        setA.add(40);

        Set<Integer> setB = new HashSet<>();
        setB.add(30);
        setB.add(40);
        setB.add(50);
        setB.add(60);

        System.out.println("Set A: " + setA);
        System.out.println("Set B: " + setB);

        Set<Integer> unionSet = new HashSet<>(setA);
        unionSet.addAll(setB);
        System.out.println("Union (A U B): " + unionSet);

        Set<Integer> intersectionSet = new HashSet<>(setA);
        intersectionSet.retainAll(setB);
        System.out.println("Intersection (A ∩ B): " + intersectionSet);

        Set<Integer> differenceSet = new HashSet<>(setA);
        differenceSet.removeAll(setB);
        System.out.println("Difference (A - B): " + differenceSet);
    }
}

