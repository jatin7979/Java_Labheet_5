1. Polymorphism: Animal → Dog

class Animal {
    void makeSound() {
        System.out.println("Animal makes a sound");
    }
}

class Dog extends Animal {
    @Override
    void makeSound() {
        System.out.println("Dog barks");
    }

    public static void main(String[] args) {
        Animal a = new Dog();  // Polymorphism
        a.makeSound();         // Calls Dog's version
    }
}
