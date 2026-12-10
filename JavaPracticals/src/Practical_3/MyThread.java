package Practical_3;


public class MyThread extends Thread {

    public void run() {

        try {
            for (int i = 1; i <= 5; i++) {

                System.out.println(getName() + " is running: " + i);

                Thread.sleep(1000);
            }

        } catch (InterruptedException e) {

            System.out.println(getName() + " was interrupted!");
        }

        System.out.println(getName() + " completed.");
    }
}
