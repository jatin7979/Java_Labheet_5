16. Interface Inheritance Example

interface Printable {
    void print();
}

interface Scannable extends Printable {
    void scan();
}

class MultiFunctionPrinter implements Scannable {
    public void print() {
        System.out.println("Printing document...");
    }
    public void scan() {
        System.out.println("Scanning document...");
    }
}

public class InterfaceInheritanceDemo {
    public static void main(String[] args) {
        MultiFunctionPrinter mfp = new MultiFunctionPrinter();
        mfp.print();
        mfp.scan();
    }
}
