package collectionpractice;

import java.util.ArrayList;

public class ArrayListDemo {

    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();

        list.add("Aarav");
        list.add("Diya");
        list.add("Rohan");
        list.add("Meera");
        list.add("Kabir");
        System.out.println(list);

        System.out.println(list.get(2));
        list.set(1, "Ananya");
        System.out.println(list);

        System.out.println(list.contains("Meera"));
        list.remove("Kabir");
        System.out.println(list);

        System.out.println(list.size());
    }
}
