// File name: Person.java
// File desription: This file contains the Person class AND two child classes
// (Professor and Student). All three classes are defined in the same file,
// with Professor and Student declared INSIDE the Person class as inner classes.
// The Person class acts as a base (parent) class with:
// - Public properties: firstName, lastName, title
// - Private property: location
// - Getter and setter for location
// - Public methods: talk(), eat(), sleep()
// The Professor class extends Person and adds a teach() method.
// The Student class extends Person and adds a study() method.
// EVERYTHING is heavily commented to explain exactly what is happening.

public class Person {

    // PUBLIC PROPERTIES
    // These properties are public.
    // This means they can be accessed directly from outside this class.
    
    public String firstName;   // Stores the person's first name (e.g., "John")
    public String lastName;    // Stores the person's last name  (e.g., "Doe")
    public String title;       // Stores the person's title (e.g., "Mr.", "Dr.")

    // PRIVATE PROPERTY
    // This property is PRIVATE.
    // Because it is private, other classes cannot directly access it.
    // Instead, we must use getter and setter methods to read or modify it.
    
    private String location;   // Represents where the person currently is.

    // CONSTRUCTOR
    // This constructor runs whenever someone creates a new Person object.
    // It initializes the public properties with the values passed in.
    // Example usage from another class:
    // Person p = new Person("John", "Doe", "Mr.");
    
    public Person(String firstName, String lastName, String title) {

        // "this" refers to the current object's properties.
        // We assign the incoming parameter values to the object's properties.
        this.firstName = firstName;   // Set the object's firstName property
        this.lastName = lastName;     // Set the object's lastName property
        this.title = title;           // Set the object's title property

        // Set a default value for the private location property.
        // The user can later change this using setLocation().
        this.location = "Unknown";
    }

    // GETTER FOR PRIVATE PROPERTY: location
    // This method allows code outside this class to READ the person's location.
    // Without a getter, private properties would be completely inaccessible.
    
    public String getLocation() {
        return this.location; // Return the private location value
    }

    // SETTER FOR PRIVATE PROPERTY: location
    // This method allows code outside this class to CHANGE the location.
    // Because the location property is private, this is the only way to update it.
    
    public void setLocation(String newLocation) {
        this.location = newLocation;  // Update the private location property
    }

    // PUBLIC METHOD: talk()
    // Prints a message that simulates the person speaking.
    // Uses the title and last name to make it realistic.
    
    public void talk() {
        System.out.println(title + " " + lastName + " says: \"Hello there!\"");
    }

    // PUBLIC METHOD: eat()
    // Prints a message that simulates the person eating.
    
    public void eat() {
        System.out.println(title + " " + lastName + " is eating.");
    }

    // PUBLIC METHOD: sleep()
    // Prints a message that simulates the person sleeping.
    
    public void sleep() {
        System.out.println(title + " " + lastName + " is sleeping.");
    }

    // INNER CLASS: Professor
    // This class represents a Professor. It EXTENDS Person, meaning it
    // inherits all public properties and methods from Person:
    // - firstName, lastName, title
    // - talk(), eat(), sleep()
    // - getLocation() and setLocation()
    //
    // This class is marked "static" so it can be created without needing an
    // outer Person instance. Without static, you would need something like:
    // Person outer = new Person(...);
    // Person.Professor prof = outer.new Professor(...);
    //
    // By making it static, you can create it simply with:
    // new Person.Professor("Albert", "Einstein", "Dr.");
    
    public static class Professor extends Person {

        // CONSTRUCTOR FOR PROFESSOR
        // The constructor takes the same parameters as the Person constructor.
        // "super()" is required because it calls the parent class constructor
        // to set firstName, lastName, and title in the Person part of this object.
        
        public Professor(String firstName, String lastName, String title) {
            super(firstName, lastName, title); // Call the Person constructor
        }

        // PROFESSOR-SPECIFIC METHOD: teach()
        // This method exists ONLY in the Professor child class.
        // It simulates the professor teaching a class.
        
        public void teach() {
            System.out.println(title + " " + lastName + " is teaching a class.");
        }
    }

    // INNER CLASS: Student
    // This class represents a Student. Like Professor, it also EXTENDS Person.
    // Inheritance:
    // The Student inherits all the Person properties and methods such as:
    // - talk(), eat(), sleep()
    // - getLocation(), setLocation()
    // The Student class adds its own custom behavior: study()
    
    public static class Student extends Person {

        // CONSTRUCTOR FOR STUDENT
        // Accepts the same parameters as Person, and passes them to super().
        
        public Student(String firstName, String lastName, String title) {
            super(firstName, lastName, title); // Calls the Person constructor
        }

        // STUDENT-SPECIFIC METHOD: study()
        // This method simulates a student studying.
        
        public void study() {
            System.out.println(title + " " + lastName + " is studying for exams.");
        }
    }
}