3. Access Modifiers (private, protected, public)

package accessdemo;

class Parent {
    private int a = 10;
    protected int b = 20;
    public int c = 30;

    void displayParent() {
        System.out.println("Private a = " + a);
        System.out.println("Protected b = " + b);
        System.out.println("Public c = " + c);
    }
}

class Child extends Parent {
    void showAccess() {
        // a is private → not accessible
        // System.out.println(a);  // ❌ Error
        System.out.println("Protected b = " + b);  // ✅ Accessible
        System.out.println("Public c = " + c);     // ✅ Accessible
    }

    public static void main(String[] args) {
        Child obj = new Child();
        obj.showAccess();
    }
}
