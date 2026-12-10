package Practical_17;


import java.util.*;
import java.util.function.*;

public class LambdaDemo {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new Employee(101, "Rahul", 50000));
        employees.add(new Employee(102, "Aman", 30000));
        employees.add(new Employee(103, "Priya", 60000));
        employees.add(new Employee(104, "Karan", 40000));

        System.out.println("Original Employee List:");

        for (Employee e : employees) {
            e.display();
        }

        // 1. Sorting using Anonymous Comparator

        Collections.sort(employees, new Comparator<Employee>() {

            public int compare(Employee e1, Employee e2) {
                return Double.compare(e1.salary, e2.salary);
            }
        });

        System.out.println("\nSorting using Anonymous Comparator:");

        for (Employee e : employees) {
            e.display();
        }

        // 2. Sorting using Lambda Expression

        employees.sort((e1, e2) ->
            Double.compare(e2.salary, e1.salary)
        );

        System.out.println("\nSorting using Lambda:");

        employees.forEach(e -> e.display());

        // 3. Predicate: Filter employees with salary > 40000

        Predicate<Employee> p = e -> e.salary > 40000;

        System.out.println("\nPredicate - Salary greater than 40000:");

        for (Employee e : employees) {
            if (p.test(e)) {
                e.display();
            }
        }

        // 4. Function: Convert employee name to uppercase

        Function<Employee, String> f =
            e -> e.name.toUpperCase();

        System.out.println("\nFunction - Uppercase Names:");

        for (Employee e : employees) {
            System.out.println(f.apply(e));
        }

        // 5. Consumer: Display employee details

        Consumer<Employee> c = e -> e.display();

        System.out.println("\nConsumer - Display Employees:");

        employees.forEach(c);

        // 6. Supplier: Generate a new Employee

        Supplier<Employee> s =
            () -> new Employee(105, "Neha", 45000);

        Employee newEmployee = s.get();

        System.out.println("\nSupplier - Generated Employee:");

        newEmployee.display();

        // 7. Method Reference

        System.out.println("\nMethod Reference:");

        employees.forEach(Employee::display);
    }
}
