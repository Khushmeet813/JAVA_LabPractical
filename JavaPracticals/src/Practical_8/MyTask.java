package Practical_8;


public class MyTask implements Runnable {

    int taskNumber;

    MyTask(int taskNumber) {
        this.taskNumber = taskNumber;
    }

    public void run() {

        System.out.println(
            "Task " + taskNumber +
            " is executing by " +
            Thread.currentThread().getName()
        );

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("Task " + taskNumber + " completed");
    }
}
