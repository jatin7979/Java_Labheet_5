10. Using super to Access Superclass Method

class Parent {
    void show() {
        System.out.println("This is parent method");
    }
}

class Child extends Parent {
    void show() {
        System.out.println("This is child method");
    }

    void display() {
        super.show(); // Call Parent’s method
        show();       // Call Child’s method
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.display();
    }
}
