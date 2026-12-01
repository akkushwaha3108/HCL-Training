package FunctionalInterface;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class PredicateWIthStream {

    static void main() {
        List<Integer> list = Arrays.asList(10,20,30,50,80,78,99);

        Predicate<Integer> iseven = n->n%2==0;

        list.stream().filter(iseven).forEach(System.out::println);
    }
}
