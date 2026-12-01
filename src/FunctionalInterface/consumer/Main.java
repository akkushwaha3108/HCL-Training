package FunctionalInterface.consumer;

import java.util.function.Consumer;

public class Main {

    static void main() {
        Consumer<Student> display = s->{
            System.out.println("Name of Student is : "+s.name);
            System.out.println("Age of Student is  : "+s.age);
        };
        Student s = new Student("Ayush",23);
        display.accept(s);
    }
}
