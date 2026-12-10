package Practical_19;

import java.util.*;
import java.util.stream.*;
import java.util.function.*;
import java.util.stream.Collectors;

public class StreamMain {

    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
            new Employee(101, "Rahul", "IT", 60000),
            new Employee(102, "Aman", "HR", 35000),
            new Employee(103, "Priya", "IT", 75000),
            new Employee(104, "Karan", "Sales", 45000),
            new Employee(105, "Neha", "HR", 55000),
            new Employee(106, "Riya", "Sales", 40000)
        );

        System.out.println("Original Employee Records:");
        employees.forEach(System.out::println);

        List<String> names = employees.stream()
            .map(e -> e.name)
            .collect(Collectors.toList());

        System.out.println("\nEmployee Names List:");
        System.out.println(names);

        Set<String> departments = employees.stream()
            .map(e -> e.department)
            .collect(Collectors.toSet());

        System.out.println("\nUnique Departments:");
        System.out.println(departments);

        String allNames = employees.stream()
            .map(e -> e.name)
            .collect(Collectors.joining(", "));

        System.out.println("\nEmployee Names Joined:");
        System.out.println(allNames);

        Map<String, List<Employee>> groups = employees.stream()
            .collect(Collectors.groupingBy(e -> e.department));

        System.out.println("\nEmployees Grouped by Department:");

        groups.forEach((dept, list) -> {
            System.out.println(dept + ":");
            list.forEach(System.out::println);
        });

        Map<Boolean, List<Employee>> partition = employees.stream()
            .collect(Collectors.partitioningBy(e -> e.salary >= 50000));

        System.out.println("\nSalary Based Partition:");

        System.out.println("Salary >= 50000:");
        partition.get(true).forEach(System.out::println);

        System.out.println("Salary < 50000:");
        partition.get(false).forEach(System.out::println);

        Map<String, Long> count = employees.stream()
            .collect(Collectors.groupingBy(
                e -> e.department,
                Collectors.counting()
            ));

        System.out.println("\nDepartment-wise Employee Count:");
        System.out.println(count);

        DoubleSummaryStatistics stats = employees.stream()
            .collect(Collectors.summarizingDouble(e -> e.salary));

        System.out.println("\nSalary Statistics:");
        System.out.println("Count: " + stats.getCount());
        System.out.println("Sum: " + stats.getSum());
        System.out.println("Average: " + stats.getAverage());
        System.out.println("Minimum: " + stats.getMin());
        System.out.println("Maximum: " + stats.getMax());
    }
}
