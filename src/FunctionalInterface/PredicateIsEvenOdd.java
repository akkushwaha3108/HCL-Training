package FunctionalInterface;

import java.util.function.Predicate;

public class PredicateIsEvenOdd {

    static void main() {
        Predicate<Integer> predicate = n->n%2==0;

        System.out.println(predicate.test(15));


    }

}
