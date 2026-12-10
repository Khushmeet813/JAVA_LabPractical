package Practical_5;


public class Counter {

    int count = 0;

    // Without synchronization
    void increment() {
        count++;
    }

    // With synchronization
    synchronized void synchronizedIncrement() {
        count++;
    }
}
