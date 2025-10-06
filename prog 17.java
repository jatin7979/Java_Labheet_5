17. Interface with Constants (Implicitly public static final)

interface ConstantsDemo {
    int MAX_VALUE = 100;  // implicitly public, static, and final
    String MESSAGE = "Interface Constants Example";
}

public class TestConstants implements ConstantsDemo {
    public static void main(String[] args) {
        System.out.println("Max Value: " + MAX_VALUE);
        System.out.println("Message: " + MESSAGE);
        // ConstantsDemo.MAX_VALUE = 200;  // ❌ ERROR: cannot assign a value to final variable
    }
}
