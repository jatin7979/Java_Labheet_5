18. Private Methods in Interface (Java 9+)

interface PrivateMethodDemo {
    default void show() {
        System.out.println("Default method calling private helper...");
        displayHelper(); // call private method
    }

    private void displayHelper() {
        System.out.println("Private method inside interface executing logic...");
    }
}

public class PrivateInterfaceTest implements PrivateMethodDemo {
    public static void main(String[] args) {
        PrivateInterfaceTest obj = new PrivateInterfaceTest();
        obj.show();
    }
}
