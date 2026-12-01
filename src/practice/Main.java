package practice;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;

public class Main {

    public static void main(String[] args) {
        List<Employee> employee = Arrays.asList(
                new Employee(1,"Ayush","IT",75000,3),
                new Employee(2,"Ayushman","Finance",90000,5),
                new Employee(3,"David","RPA",9000,2),
                new Employee(5, "Rohit", "IT", 55000, 1),
                new Employee(6, "Sneha", "HR", 80000, 6),
                new Employee(7, "Karan", "Finance", 95000, 7),
                new Employee(8, "Ankit", "IT", 40000, 2)
        );

       Predicate<Employee> p = emp->emp.getSalary()>60000;

        for(Employee emp : employee)
        {
            System.out.println(p.test(emp));
        }

        Predicate<Employee> p1 = emp->emp.getDepartment()=="IT";

        for (Employee emp : employee)
        {
            System.out.println(p1.test(emp));
        }

        Function<Employee,String> fnn = employee1 -> {
           return employee1.getName().toUpperCase();
        };
        for (Employee emp :employee)
        {
            System.out.println(fnn.apply(emp));
        }

        Consumer<Employee> cons = employee1 -> {
            System.out.println("employe id is "+employee1.getId() + " Name of employee is "+employee1.getName()+ " total number of experience is " +employee1.getExperience());

        };

        for (Employee emp :employee)
        {
            cons.accept(emp);
        }
    }
}
