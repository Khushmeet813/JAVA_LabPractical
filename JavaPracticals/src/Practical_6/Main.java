package Practical_6;


public class Main {

    public static void main(String[] args) {

        SharedResource obj = new SharedResource();

        // Synchronized block demonstration
        System.out.println("=== SYNCHRONIZED BLOCK ===");

        MyThread t1 = new MyThread(obj, 1, "Thread-1");
        MyThread t2 = new MyThread(obj, 2, "Thread-2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        // Synchronized method demonstration
        System.out.println("\n=== SYNCHRONIZED METHOD ===");

        MyThread t3 = new MyThread(obj, 3, "Thread-3");
        MyThread t4 = new MyThread(obj, 3, "Thread-4");

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        }
        catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nProgram completed!");
    }
}
