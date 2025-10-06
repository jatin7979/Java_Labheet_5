19. Implementing Multiple Interfaces

interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class AllInOnePrinter implements Printable, Scannable {
    public void print() {
        System.out.println("Printing document...");
    }
    public void scan() {
        System.out.println("Scanning document...");
    }
}

public class MultipleInterfacesDemo {
    public static void main(String[] args) {
        AllInOnePrinter device = new AllInOnePrinter();
        device.print();
        device.scan();
    }
}
