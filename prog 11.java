11. Abstract Class Example: Shape → Circle & Rectangle

abstract class Shape {
    abstract void draw(); // abstract method
}

class Circle extends Shape {
    void draw() {
        System.out.println("Drawing a Circle");
    }
}

class Rectangle extends Shape {
    void draw() {
        System.out.println("Drawing a Rectangle");
    }
}

public class TestShape {
    public static void main(String[] args) {
        Shape s1 = new Circle();    // polymorphic reference
        Shape s2 = new Rectangle();
        s1.draw();
        s2.draw();
    }
}
