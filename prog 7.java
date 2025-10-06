7. Final Class – Cannot Be Inherited

final class FinalClass {
    void show() {
        System.out.println("Inside a final class");
    }
}

// class SubClass extends FinalClass {  // ❌ Error: cannot subclass final class
// }

class Test {
    public static void main(String[] args) {
        FinalClass fc = new FinalClass();
        fc.show();
    }
}
