package Practical_9;


import java.util.concurrent.*;

public class Main {

    public static void main(String[] args) {

        // Create ExecutorService
        ExecutorService executor =
                Executors.newFixedThreadPool(3);

        try {

            // Submit three Callable tasks
            Future<Integer> f1 =
                    executor.submit(new MyTask(5, 1));

            Future<Integer> f2 =
                    executor.submit(new MyTask(6, 2));

            Future<Integer> f3 =
                    executor.submit(new MyTask(10, 3));

            // Get results
            System.out.println("Factorial of 5: " + f1.get());

            System.out.println("Square of 6: " + f2.get());

            System.out.println("Sum from 1 to 10: " + f3.get());

        } catch (InterruptedException | ExecutionException e) {

            System.out.println(e);

        } finally {

            executor.shutdown();
        }

        // ScheduledExecutorService
        ScheduledExecutorService scheduler =
                Executors.newScheduledThreadPool(1);

        System.out.println("\nWaiting for scheduled task...");

        scheduler.schedule(() -> {

            System.out.println("Scheduled task executed after 3 seconds!");

            scheduler.shutdown();

        }, 3, TimeUnit.SECONDS);
    }
}
