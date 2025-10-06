15. Two Interfaces with Same Default Method (Conflict Resolution)

interface A {
    default void greet() {
        System.out.println("Hello from Interface A");
    }
}

interface B {
    default void greet() {
        System.out.println("Hello from Interface B");
    }
}

class C implements A, B {
    public void greet() {
        // resolving conflict explicitly
        A.super.greet();
        B.super.greet();
        System.out.println("Hello from Class C (resolved conflict)");
    }
}

public class InterfaceConflictDemo {
    public static void main(String[] args) {
        C obj = new C();
        obj.greet();
    }
}
