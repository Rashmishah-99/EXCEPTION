class Vehicle {
    String make;
    String model;
    int year;


    public Vehicle(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }


    public void start() {
        System.out.println("Vehicle is starting...");
    }

    public void stop() {
        System.out.println("Vehicle is stopping...");
    }
}


class Car extends Vehicle {
    int numDoors;
    boolean isConvertible;

  
     Car(String make, String model, int year, int numDoors, boolean isConvertible) {
        super(make, model, year);
        this.numDoors = numDoors;
        this.isConvertible = isConvertible;
    }


     void accelerate() {
        System.out.println("Car is accelerating...");
    }
}
class Motorcycle extends Vehicle {
    boolean hasFairing;
    int numWheels;

     Motorcycle(String make, String model, int year, boolean hasFairing, int numWheels) {
        super(make, model, year);
        this.hasFairing = hasFairing;
        this.numWheels = numWheels;
    }

 
     void wheelie() {
        System.out.println("Motorcycle is doing a wheelie...");
    }
}


 class VehicleTest {
    public static void main(String Z[] ) {
        Car car = new Car("Toyota", "Camry", 2020, 4, false);
        Motorcycle motorcycle = new Motorcycle("Yamaha", "YZF-R1", 2022, true, 2);


        car.start();
        car.stop();
        motorcycle.start();
        motorcycle.stop();

      
        car.accelerate();
        motorcycle.wheelie();
    }
}