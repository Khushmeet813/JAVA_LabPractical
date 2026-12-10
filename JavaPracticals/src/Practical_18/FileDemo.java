package Practical_18;


import java.util.*;
import java.util.stream.*;

public class FileDemo {

    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
            10, 20, 30, 40, 50, 20, 60, 70, 80, 90
        );

        System.out.println("Original List:");
        System.out.println(numbers);

        // 1. filter() - Get numbers greater than 30
        System.out.println("\nFilter:");

        numbers.stream()
            .filter(n -> n > 30)
            .forEach(System.out::println);

        // 2. map() - Square each number
        System.out.println("\nMap - Square:");

        numbers.stream()
            .map(n -> n * n)
            .forEach(System.out::println);

        // 3. sorted() - Sort numbers
        System.out.println("\nSorted:");

        numbers.stream()
            .sorted()
            .forEach(System.out::println);

        // 4. distinct() - Remove duplicates
        System.out.println("\nDistinct:");

        numbers.stream()
            .distinct()
            .forEach(System.out::println);

        // 5. limit() - Display first 5 numbers
        System.out.println("\nLimit:");

        numbers.stream()
            .limit(5)
            .forEach(System.out::println);

        // 6. skip() - Skip first 3 numbers
        System.out.println("\nSkip:");

        numbers.stream()
            .skip(3)
            .forEach(System.out::println);

        // 7. count() - Count numbers greater than 30
        long count = numbers.stream()
            .filter(n -> n > 30)
            .count();

        System.out.println("\nCount: " + count);

        // 8. min() - Find minimum number
        int min = numbers.stream()
            .min(Integer::compareTo)
            .get();

        System.out.println("\nMinimum: " + min);

        // 9. max() - Find maximum number
        int max = numbers.stream()
            .max(Integer::compareTo)
            .get();

        System.out.println("Maximum: " + max);

        // 10. findFirst() - Find first number greater than 30
        Optional<Integer> first = numbers.stream()
            .filter(n -> n > 30)
            .findFirst();

        System.out.println("\nFirst Number: " + first.get());

        // 11. anyMatch() - Check if any number is greater than 80
        boolean result = numbers.stream()
            .anyMatch(n -> n > 80);

        System.out.println("\nAny number greater than 80: " + result);

        // 12. reduce() - Calculate sum
        int sum = numbers.stream()
            .reduce(0, (a, b) -> a + b);

        System.out.println("\nSum using Reduce: " + sum);

        // 13. Conventional loop comparison
        int loopSum = 0;

        for (int n : numbers) {
            loopSum = loopSum + n;
        }

        System.out.println("Sum using Loop: " + loopSum);
    }
}
