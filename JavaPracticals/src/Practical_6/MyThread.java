package Practical_6;


public class MyThread extends Thread {

    SharedResource obj;
    int choice;

    MyThread(SharedResource obj, int choice, String name) {

        this.obj = obj;
        this.choice = choice;
        setName(name);
    }

    public void run() {

        if (choice == 1) {
            obj.task1();
        }
        else if (choice == 2) {
            obj.task2();
        }
        else {
            obj.synchronizedTask();
        }
    }
}
