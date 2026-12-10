package Practical_4;


public class MyThread extends Thread {

    public void run() {

        try {
            System.out.println(getName() + " is running");

            Thread.sleep(3000);

            System.out.println(getName() + " finished sleeping");

        } catch (InterruptedException e) {

            System.out.println("Thread interrupted");
        }
    }
}
