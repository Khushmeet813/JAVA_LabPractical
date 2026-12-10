package Practical_7;


import java.util.LinkedList;
import java.util.Queue;

public class Buffer {

    Queue<Integer> buffer = new LinkedList<>();

    int capacity = 3;

    // Producer adds items
    synchronized void produce(int item) {

        try {

            while (buffer.size() == capacity) {

                System.out.println("Buffer is full. Producer waiting...");
                wait();
            }

            buffer.add(item);

            System.out.println("Produced: " + item);
            System.out.println("Buffer: " + buffer);

            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    // Consumer removes items
    synchronized void consume() {

        try {

            while (buffer.isEmpty()) {

                System.out.println("Buffer is empty. Consumer waiting...");
                wait();
            }

            int item = buffer.remove();

            System.out.println("Consumed: " + item);
            System.out.println("Buffer: " + buffer);

            notifyAll();

        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }
}

