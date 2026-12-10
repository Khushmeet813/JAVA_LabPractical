package Practical_6;


public class SharedResource {

    // First operation
    void task1() {

        System.out.println(
            Thread.currentThread().getName() + " entered Task 1"
        );

        synchronized (this) {

            System.out.println("Task 1 critical section");

            for (int i = 1; i <= 3; i++) {
                System.out.println("Task 1: " + i);
            }
        }

        System.out.println("Task 1 completed");
    }

    // Second operation
    void task2() {

        System.out.println(
            Thread.currentThread().getName() + " entered Task 2"
        );

        synchronized (this) {

            System.out.println("Task 2 critical section");

            for (int i = 1; i <= 3; i++) {
                System.out.println("Task 2: " + i);
            }
        }

        System.out.println("Task 2 completed");
    }

    // Synchronized method
    synchronized void synchronizedTask() {

        System.out.println(
            Thread.currentThread().getName() + " executing synchronized method"
        );

        for (int i = 1; i <= 3; i++) {
            System.out.println("Method: " + i);
        }
    }
}
