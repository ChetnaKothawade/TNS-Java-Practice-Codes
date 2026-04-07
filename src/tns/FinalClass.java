package tns;

final class Vehicle {
    void run() {
        System.out.println("Vehicle is running");
    }
}

// class Car extends Vehicle { } //Error: cannot inherit final class

public class FinalClass {

    public static void main(String[] args) {

        Vehicle v = new Vehicle();
        v.run();
    }
}