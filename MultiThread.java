import java.util.Random;

// Shared class to hold the random number
class SharedNumber {
    int num;
    boolean numAvailable = false;

    // Synchronized method to generate and set the number
    synchronized void generateNumber() {
        Random random = new Random();
        num = random.nextInt(100); // Generate random number between 0 and 99
        numAvailable = true; // Mark number as available
        System.out.println("Generated Number: " + num);
        notifyAll(); // Notify waiting threads
    }

    // Synchronized method to handle even numbers
    synchronized void handleEvenNumber() {
        while (true) {
            while (!numAvailable || num % 2 != 0) {
                try {
                    wait(); // Wait until a number is available and even
                } catch (InterruptedException e) {
                    System.out.println("SquareCalculator interrupted: " + e.getMessage());
                }
            }
            int square = num * num;
            System.out.println("Square of " + num + " is: " + square);
            numAvailable = false; // Mark number as processed
            notifyAll(); // Notify other threads
        }
    }

    // Synchronized method to handle odd numbers
    synchronized void handleOddNumber() {
        while (true) {
            while (!numAvailable || num % 2 == 0) {
                try {
                    wait(); // Wait until a number is available and odd
                } catch (InterruptedException e) {
                    System.out.println("CubeCalculator interrupted: " + e.getMessage());
                }
            }
            int cube = num * num * num;
            System.out.println("Cube of " + num + " is: " + cube);
            numAvailable = false; // Mark number as processed
            notifyAll(); // Notify other threads
        }
    }
}

// Thread to generate numbers
class NumberGenerator extends Thread {
    private final SharedNumber sn;

    public NumberGenerator(SharedNumber sn) {
        this.sn = sn;
    }

    @Override
    public void run() {
        while (true) {
            sn.generateNumber();
            try {
                Thread.sleep(1000); // Generate a number every second
            } catch (InterruptedException e) {
                System.out.println("NumberGenerator interrupted: " + e.getMessage());
            }
        }
    }
}

// Thread to calculate square of even numbers
class SquareCalculator extends Thread {
    private final SharedNumber sn;

    public SquareCalculator(SharedNumber sn) {
        this.sn = sn;
    }

    @Override
    public void run() {
        sn.handleEvenNumber();
    }
}

// Thread to calculate cube of odd numbers
class CubeCalculator extends Thread {
    private final SharedNumber sn;

    public CubeCalculator(SharedNumber sn) {
        this.sn = sn;
    }

    @Override
    public void run() {
        sn.handleOddNumber();
    }
}

// Main class
public class MultiThread {
    public static void main(String[] args) {
        SharedNumber sn = new SharedNumber();

        // Create and start threads
        NumberGenerator generator = new NumberGenerator(sn);
        SquareCalculator sqcal = new SquareCalculator(sn);
        CubeCalculator cubecal = new CubeCalculator(sn);

        generator.start();
        sqcal.start();
        cubecal.start();
    }
}
