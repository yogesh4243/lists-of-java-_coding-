package java_coding;


class Person {
    // Attributes
    private String name;
    private int age;

    // Constructor to initialize name and age
    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    // Method to display person details
    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }

    // Main method to run the code
    public static void main(String[] args) {
        // Creating two Person objects
        Person p1 = new Person("John", 25);
        Person p2 = new Person("Alice", 30);

        // Displaying their details
        p1.display();
        p2.display();
    }
}

