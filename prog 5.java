5. Final Method – Cannot Be Overridden

class A {
    final void display() {
        System.out.println("Final method in class A");
    }
}

class B extends A {
    // void display() {  // ❌ Compiler error: Cannot override final method
    //     System.out.println("Trying to override final method");
    // }

    public static void main(String[] args) {
        B obj = new B();
        obj.display();
    }
}
