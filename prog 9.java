9. Superclass Reference → Subclass Object

class Animal {
    void makeSound() {
        System.out.println("Animal sound");
    }
}

class Cat extends Animal {
    void makeSound() {
        System.out.println("Cat meows");
    }

    public static void main(String[] args) {
        Animal a = new Cat();  // Superclass reference
        a.makeSound();         // Calls Cat's overridden method
    }
}
