package FunctionalInterface.methodreference;

import java.util.function.Function;

public class RefToStatic {

    static void main() {
        Function<String,Integer> fun = Integer::parseInt;

        System.out.println(fun.apply("6788"));
    }
}
