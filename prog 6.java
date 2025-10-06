6. Final Variable – Cannot Be Modified

class FinalVariableDemo {
    final int MAX_SPEED = 120;

    void changeSpeed() {
        // MAX_SPEED = 150;  // ❌ Error: cannot assign a value to final variable
        System.out.println("Max speed is: " + MAX_SPEED);
    }

    public static void main(String[] args) {
        FinalVariableDemo obj = new FinalVariableDemo();
        obj.changeSpeed();
    }
}
