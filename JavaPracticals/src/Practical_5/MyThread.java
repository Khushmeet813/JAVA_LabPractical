package Practical_5;


public class MyThread extends Thread {

    Counter counter;
    boolean sync;

    MyThread(Counter counter, boolean sync) {
        this.counter = counter;
        this.sync = sync;
    }

    public void run() {

        for (int i = 1; i <= 1000; i++) {

            if (sync) {
                counter.synchronizedIncrement();
            } else {
                counter.increment();
            }
        }
    }
}
