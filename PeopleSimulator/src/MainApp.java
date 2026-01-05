// File: MainApp.java
// This program demonstrates how to use the Person, Professor, and Student classes.
// It creates objects of each type, sets their properties, and calls their methods
// to simulate real-life actions like talking, eating, sleeping, teaching, and studying.

// Importing is NOT required because MainApp is in the same folder as Person.java.

// Begin class definition for MainApp (the class containing the main method)
public class MainApp {

    // The main method: the starting point of ANY Java application.
    public static void main(String[] args) {

        // Demonstrating Professor object:

        // Creating a Professor object using the nested Professor class inside Person.
        // Syntax: OuterClass.InnerClass object = new OuterClass.InnerClass(parameters);
        Person.Professor prof = new Person.Professor(
                "Albert",       // First name of the professor
                "Einstein",     // Last name of the professor
                "Dr."           // Title of the professor
        );

        // Setting the professor's location using the public setter method.
        prof.setLocation("Princeton University");

        // Displaying what the professor is doing using inherited and child methods.
        prof.talk();        // Person method
        prof.eat();         // Person method
        prof.sleep();       // Person method
        prof.teach();       // Professor-specific method

        // Printing a blank line for clean separation in the console
        System.out.println();

        // Demonstrating Student object:

        // Creating a Student object using the nested Student class inside Person.
        Person.Student student = new Person.Student(
                "Marie",        // First name of the student
                "Curie",        // Last name of the student
                "Ms."           // Title of the student
        );

        // Setting the student's location using the public setter method.
        student.setLocation("Sorbonne University");

        // Displaying what the student is doing using inherited and child methods.
        student.talk();     // Person method
        student.eat();      // Person method
        student.sleep();    // Person method
        student.study();    // Student-specific method

        // Printing a final blank line to keep the console clean
        System.out.println();
    }
}