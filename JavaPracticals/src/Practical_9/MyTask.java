package Practical_9;


import java.util.concurrent.Callable;

public class MyTask implements Callable<Integer> {

    int number;
    int choice;

    MyTask(int number, int choice) {
        this.number = number;
        this.choice = choice;
    }

    public Integer call() {

        if (choice == 1) {

            // Factorial
            int fact = 1;

            for (int i = 1; i <= number; i++) {
                fact = fact * i;
            }

            return fact;
        }

        else if (choice == 2) {

            // Square
            return number * number;
        }

        else {

            // Sum from 1 to number
            int sum = 0;

            for (int i = 1; i <= number; i++) {
                sum = sum + i;
            }

            return sum;
        }
    }
}
