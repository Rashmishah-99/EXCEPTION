// Main class
public class ThreadDemo {
    public static void main(String[] args) {
        // Creating threads
        MyThread thread1 = new MyThread("Thread-1");
        MyThread thread2 = new MyThread("Thread-2");

        // Start the threads
        thread1.start();
        thread2.start();

        try {
            // Rename a thread
            thread1.setName("Renamed-Thread-1");
            System.out.println("Thread renamed to: " + thread1.getName());

            // Wait (join) for thread1 to complete
            thread1.join();
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e.getMessage());
        }

        // Display details of thread2
        System.out.println("Details of thread2:");
        System.out.println("Name: " + thread2.getName());
        System.out.println("State: " + thread2.getState());
        System.out.println("Priority: " + thread2.getPriority());
    }
}

// Custom thread class
class MyThread extends Thread {
    public MyThread(String name) {
        super(name); // Set thread name using constructor
    }

    @Override
    public void run() {
        System.out.println("Thread started: " + getName());
        for (int i = 0; i < 5; i++) {
            try {
                System.out.println(getName() + " is running... Count: " + i);
                Thread.sleep(1000); // Sleep for 1 second
            } catch (InterruptedException e) {
                System.out.println(getName() + " interrupted: " + e.getMessage());
            }
        }
        System.out.println("Thread ended: " + getName());
    }
}
