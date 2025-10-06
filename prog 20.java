20. Achieving Multiple Inheritance Using Interfaces

interface Engine {
    void start();
}

interface Wheels {
    void rotate();
}

class Car implements Engine, Wheels {
    public void start() {
        System.out.println("Car engine started");
    }

    public void rotate() {
        System.out.println("Car wheels are rotating");
    }
}

public class MultipleInheritanceDemo {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.rotate();
    }
}
