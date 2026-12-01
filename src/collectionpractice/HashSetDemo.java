package collectionpractice;

import java.util.HashSet;

public class HashSetDemo {

    public static void main(String[] args) {
        HashSet<Integer> a = new HashSet<>();
        a.add(10);
        a.add(20);
        a.add(30);

        HashSet<Integer> b = new HashSet<>();
        b.add(30);
        b.add(40);
        b.add(50);

        HashSet<Integer> union = new HashSet<>(a);
        union.addAll(b);
        System.out.println("Union: " + union);

        HashSet<Integer> intersection = new HashSet<>(a);
        intersection.retainAll(b);
        System.out.println("Intersection: " + intersection);

        HashSet<Integer> difference = new HashSet<>(a);
        difference.removeAll(b);
        System.out.println("Difference: " + difference);
    }
}
