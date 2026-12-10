package Practical_4;


public class Main {

    public static void main(String[] args) {

        // Creating thread
        MyThread t1 = new MyThread();

        t1.setName("MyThread");

        // NEW state
        System.out.println("State: " + t1.getState());

        // Start thread
        t1.start();

        // RUNNABLE state
        System.out.println("State: " + t1.getState());

        try {

            // Wait for thread to enter sleep
            Thread.sleep(500);

            // TIMED_WAITING state
            System.out.println("State: " + t1.getState());

            // WAITING state demonstration using join
            Thread t2 = new Thread(() -> {
                try {
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    System.out.println(e);
                }
            });

            t2.start();
            t2.join();

            // TERMINATED state
            t1.join();

            System.out.println("State: " + t1.getState());

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        // Creating daemon thread
        Thread daemon = new Thread(() -> {

            while (true) {
                System.out.println("Daemon thread running");

                try {
                    Thread.sleep(500);
                } catch (InterruptedException e) {
                    break;
                }
            }
        });

        daemon.setDaemon(true);

        System.out.println("Is Daemon: " + daemon.isDaemon());

        daemon.start();

        // Thread priorities
        Thread p1 = new Thread();
        Thread p2 = new Thread();

        p1.setName("Low Priority");
        p2.setName("High Priority");

        p1.setPriority(Thread.MIN_PRIORITY);
        p2.setPriority(Thread.MAX_PRIORITY);

        System.out.println(p1.getName() + ": " + p1.getPriority());
        System.out.println(p2.getName() + ": " + p2.getPriority());

    }
}
