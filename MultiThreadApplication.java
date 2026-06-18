import java.util.Random;

// Shared class to hold the random number
class SharedNumber {
    int number;
    boolean numberAvailable = false;

    // Synchronized method to generate and set the number
    synchronized void generateNumber() {
        Random random = new Random();
        number = random.nextInt(100); // Generate random number between 0 and 99
        numberAvailable = true; // Mark number as available
        System.out.println("Generated Number: " + number);
        notifyAll(); // Notify waiting threads
    }

    // Synchronized method to handle even numbers
    synchronized void handleEvenNumber() {
        while (true) {
            while (!numberAvailable || number % 2 != 0) {
                try {
                    wait(); // Wait until a number is available and even
                } catch (InterruptedException e) {
                    System.out.println("SquareCalculator interrupted: " + e.getMessage());
                }
            }
            int square = number * number;
            System.out.println("Square of " + number + " is: " + square);
            numberAvailable = false; // Mark number as processed
            notifyAll(); // Notify other threads
        }
    }

    // Synchronized method to handle odd numbers
    synchronized void handleOddNumber() {
        while (true) {
            while (!numberAvailable || number % 2 == 0) {
                try {
                    wait(); // Wait until a number is available and odd
                } catch (InterruptedException e) {
                    System.out.println("CubeCalculator interrupted: " + e.getMessage());
                }
            }
            int cube = number * number * number;
            System.out.println("Cube of " + number + " is: " + cube);
            numberAvailable = false; // Mark number as processed
            notifyAll(); // Notify other threads
        }
    }
}

// Thread to generate numbers
class NumberGenerator extends Thread {
    private final SharedNumber sharedNumber;

    public NumberGenerator(SharedNumber sharedNumber) {
        this.sharedNumber = sharedNumber;
    }

    @Override
    public void run() {
        while (true) {
            sharedNumber.generateNumber();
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
    private final SharedNumber sharedNumber;

    public SquareCalculator(SharedNumber sharedNumber) {
        this.sharedNumber = sharedNumber;
    }

    @Override
    public void run() {
        sharedNumber.handleEvenNumber();
    }
}

// Thread to calculate cube of odd numbers
class CubeCalculator extends Thread {
    private final SharedNumber sharedNumber;

    public CubeCalculator(SharedNumber sharedNumber) {
        this.sharedNumber = sharedNumber;
    }

    @Override
    public void run() {
        sharedNumber.handleOddNumber();
    }
}

// Main class
public class MultiThreadApplication {
    public static void main(String[] args) {
        SharedNumber sharedNumber = new SharedNumber();

        // Create and start threads
        NumberGenerator generator = new NumberGenerator(sharedNumber);
        SquareCalculator squareCalculator = new SquareCalculator(sharedNumber);
        CubeCalculator cubeCalculator = new CubeCalculator(sharedNumber);

        generator.start();
        squareCalculator.start();
        cubeCalculator.start();
    }
}
