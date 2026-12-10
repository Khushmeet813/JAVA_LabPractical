package Practical_3;


public class Main {

    public static void main(String[] args) {

        // Creating three threads
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        t1.setName("Thread-1");
        t2.setName("Thread-2");
        t3.setName("Thread-3");

        // Starting first thread
        t1.start();

        // Starting second thread
        t2.start();

        // Starting third thread
        t3.start();

        try {

            // Sleep operation
            System.out.println("Main thread sleeping...");
            Thread.sleep(2000);

            // Interrupt third thread
            System.out.println("Interrupting Thread-3...");
            t3.interrupt();

            // Join operation
            System.out.println("Waiting for Thread-1...");
            t1.join();

            System.out.println("Thread-1 finished!");

            t2.join();
            t3.join();

            System.out.println("All threads completed!");

        } catch (InterruptedException e) {

            System.out.println("Main thread interrupted!");
        }
    }
}
