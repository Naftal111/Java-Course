package Week8;

// This program demonstrates Upcasting, Downcasting, and how to prevent
// the dreaded ClassCastException using the 'instanceof' operator.

class Vehicle { }

class Car extends Vehicle {
    public void openTrunk() {
        System.out.println("Trunk opened.");
    }
}

class Bike extends Vehicle { }

// Main class
public class CastingDemo {

    public static void main(String[] args) {

        // UPCASTING (implicit): subclass object assigned to a superclass reference.
        // This is always safe.
        Vehicle v1 = new Car();
        Vehicle v2 = new Bike();

        System.out.println("Upcasting successful.");

        // DOWNCASTING (explicit) is DANGEROUS if you don't check the actual type.
        // THE BUG: v2 is actually a Bike, but we'd be forcing it to be a Car.
        // Uncommenting the lines below crashes with a ClassCastException.
        // Car myCar = (Car) v2;
        // myCar.openTrunk();

        // THE FIX: use 'instanceof' to check the type BEFORE downcasting.
        System.out.println("\nChecking types safely...");

        if (v1 instanceof Car) {
            // Safe: v1 really is a Car.
            Car c1 = (Car) v1;
            c1.openTrunk();
        }

        if (v2 instanceof Car) {
            // Does NOT run: v2 is a Bike.
            System.out.println("This will not print.");
        } else {
            System.out.println("v2 is not a Car, it is a Bike. Downcasting prevented!");
        }
    }
}