13. Interface Reference Example

interface Movable {
    void moveUp();
    void moveDown();
}

class Robot implements Movable {
    public void moveUp() {
        System.out.println("Robot moves up");
    }
    public void moveDown() {
        System.out.println("Robot moves down");
    }
}

public class InterfaceReferenceDemo {
    public static void main(String[] args) {
        Movable m; // interface reference
        m = new Robot(); // reference to object
        m.moveUp();
        m.moveDown();
    }
}
