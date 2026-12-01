package FunctionalInterface.methodreference;

import java.util.Arrays;
import java.util.List;

public class SortString {

    static void main() {
        List<String> name = Arrays.asList("Ayush","Rahul","Pinku","Kiku");

        name.sort(String::compareToIgnoreCase);
        System.out.println(name);
    }
}
