package FunctionalInterface.supplier;

import java.time.LocalDateTime;
import java.time.chrono.ChronoLocalDateTime;
import java.util.Random;
import java.util.function.Supplier;

public class RandomNo {

    static void main() {
        Supplier<Integer> randomnumber = ()->
            new Random().nextInt(100);


            System.out.println(randomnumber.get());

            Supplier<LocalDateTime> supplier = ()->
                 LocalDateTime.now();
    }
}

