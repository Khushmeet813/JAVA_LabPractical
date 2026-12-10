package Practical_8;


import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) {

        // Create fixed thread pool of 3 threads
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        // Submit five tasks
        for (int i = 1; i <= 5; i++) {

            MyTask task = new MyTask(i);

            executor.submit(task);
        }

        // Shutdown executor
        executor.shutdown();

        System.out.println("Executor shutdown initiated");

        try {

            // Wait for all tasks to finish
            if (executor.awaitTermination(10, TimeUnit.SECONDS)) {

                System.out.println("All tasks completed!");

            } else {

                System.out.println("Time limit reached");

                executor.shutdownNow();
            }

        } catch (InterruptedException e) {

            executor.shutdownNow();

            System.out.println(e);
        }
    }
}
