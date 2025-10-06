2. Using super to Call Superclass Constructor

class Person {
    String name;

    Person(String name) {
        this.name = name;
        System.out.println("Person constructor called.");
    }
}

class Student extends Person {
    int rollNo;

    Student(String name, int rollNo) {
        super(name); // Call Person constructor
        this.rollNo = rollNo;
        System.out.println("Student constructor called.");
    }

    public static void main(String[] args) {
        Student s = new Student("Ayush", 101);
        System.out.println("Name: " + s.name + ", Roll No: " + s.rollNo);
    }
}
