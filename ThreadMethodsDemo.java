// Main class
public class ThreadMethodsDemo {
    public static void main(String[] args) {
        // Creating threads
        MyThread t1 = new MyThread("Thread-A");
        MyThread t2 = new MyThread("Thread-B");

        // Set priorities for the threads
        t1.setPriority(Thread.MAX_PRIORITY); // Highest priority
        t2.setPriority(Thread.MIN_PRIORITY); // Lowest priority

        // Start threads
        t1.start();
        t2.start();

        // Display thread details
        System.out.println("Thread Name: " + t1.getName());
        System.out.println("Thread Priority: " + t1.getPriority());
        System.out.println("Thread Name: " + t2.getName());
        System.out.println("Thread Priority: " + t2.getPriority());

        // Rename a thread
        t1.setName("Renamed-Thread-A");
        System.out.println("Thread1 renamed to: " + t1.getName());
    }
}

// Custom thread class
class MyThread extends Thread {
    public MyThread(String name) {
        super(name); // Set thread name using constructor
    }

    @Override
    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                System.out.println(getName() + " is running... Count: " + i);
                Thread.sleep(1000); // Pause thread for 1 second
            }
        } catch (InterruptedException e) {
            System.out.println(getName() + " interrupted: " + e.getMessage());
        }
        System.out.println(getName() + " has finished execution.");
    }
}
