package FunctionalInterface.function;

public class Function {
    //used to transform one input into another value
    //abstract method apply()
    static void main() {
        java.util.function.Function<Integer,Integer> fun = n->n*n;
        System.out.println(fun.apply(4));

        java.util.function.Function<Integer,Integer> multiply = n->n*2;
        java.util.function.Function<Integer,Integer> add = n->n+2;

        java.util.function.Function<Integer,Integer> result = multiply.andThen(add);

        System.out.println(result.apply(5));

    }
}
