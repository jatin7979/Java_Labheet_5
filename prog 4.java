4. Multilevel Inheritance: Vehicle → Car → ElectricCar

class Vehicle {
    void start() {
        System.out.println("Vehicle started");
    }
}

class Car extends Vehicle {
    void accelerate() {
        System.out.println("Car is accelerating");
    }
}

class ElectricCar extends Car {
    void chargeBattery() {
        System.out.println("ElectricCar is charging");
    }

    public static void main(String[] args) {
        ElectricCar ec = new ElectricCar();
        ec.start();
        ec.accelerate();
        ec.chargeBattery();
    }
}
