package Practical_2;


public class Main {

    public static void main(String[] args) {

        // Thread using Thread class
    	ThreadPractical t1 = new ThreadPractical();

        // Thread using Runnable interface
        Runnable task = new Runnable() {

            public void run() {

                for (int i = 1; i <= 5; i++) {

                    System.out.println(
                        Thread.currentThread().getName() + " : " + i
                    );

                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        System.out.println(e);
                    }
                }
            }
        };

        Thread t2 = new Thread(task);

        // Set thread names
        t1.setName("Thread-1");
        t2.setName("Thread-2");

        // Start both threads
        t1.start();
        t2.start();
    }
}
