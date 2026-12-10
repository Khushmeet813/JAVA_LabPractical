package Practical_5;


public class Main {

    public static void main(String[] args) {

        Counter c1 = new Counter();

        // Without synchronization
        MyThread t1 = new MyThread(c1, false);
        MyThread t2 = new MyThread(c1, false);

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Without Synchronization:");
        System.out.println("Final Count: " + c1.count);

        // With synchronization
        Counter c2 = new Counter();

        MyThread t3 = new MyThread(c2, true);
        MyThread t4 = new MyThread(c2, true);

        t3.start();
        t4.start();

        try {
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("\nWith Synchronization:");
        System.out.println("Final Count: " + c2.count);
    }
}
