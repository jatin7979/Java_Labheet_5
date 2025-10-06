14. Interface with Static and Default Methods

interface Displayable {
    void show(); // abstract method
    
    default void message() { // default method
        System.out.println("Default method in interface");
    }
    
    static void info() { // static method
        System.out.println("Static method in interface");
    }
}

class Display implements Displayable {
    public void show() {
        System.out.println("Showing display content");
    }
}

public class InterfaceMethodsDemo {
    public static void main(String[] args) {
        Display d = new Display();
        d.show();
        d.message();        // call default method
        Displayable.info(); // call static method
    }
}
