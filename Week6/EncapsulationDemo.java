package Week6;

// ============================================================
// POORLY DESIGNED CLASS (Violates Encapsulation)
// ============================================================
class BadStudent {
    // PUBLIC fields: ANY other class can change them directly.
    // There is no validation. A student's age could be set to -100!
    public String name;
    public int age;
    public double gpa;
}

// ============================================================
// WELL-DESIGNED CLASS (Follows Encapsulation)
// ============================================================
class GoodStudent {
    // PRIVATE fields: hidden from other classes.
    // They can only be accessed through the public methods below.
    private String name;
    private int age;
    private double gpa;

    // Constructor to initialize the fields safely.
    public GoodStudent(String name, int age, double gpa) {
        this.name = name;
        setAge(age);  // Use setter for validation
        setGpa(gpa);  // Use setter for validation
    }

    // GETTER and SETTER for name
    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    // GETTER for age
    public int getAge() {
        return age;
    }

    // SETTER for age with VALIDATION
    public void setAge(int age) {
        if (age >= 0 && age <= 150) {
            this.age = age;
        } else {
            System.out.println("Error: Invalid age. Age must be between 0 and 150.");
        }
    }

    // GETTER for GPA
    public double getGpa() {
        return gpa;
    }

    // SETTER for GPA with VALIDATION
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            System.out.println("Error: Invalid GPA. GPA must be between 0.0 and 4.0.");
        }
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
// This program demonstrates why encapsulation is important.
public class EncapsulationDemo {

    public static void main(String[] args) {

        System.out.println("=== TESTING BAD STUDENT ===");

        BadStudent bad = new BadStudent();

        // Direct access to public fields. No validation!
        bad.name = "Alice";
        bad.age = -100;   // No error! Impossible in real life.
        bad.gpa = 15.5;   // No error! GPA cannot be 15.5.

        System.out.println("BadStudent Name: " + bad.name);
        System.out.println("BadStudent Age: " + bad.age + " (Corrupted!)");
        System.out.println("BadStudent GPA: " + bad.gpa + " (Corrupted!)");

        System.out.println("\n=== TESTING GOOD STUDENT ===");

        GoodStudent good = new GoodStudent("Bob", 20, 3.5);

        System.out.println("GoodStudent Name: " + good.getName());
        System.out.println("GoodStudent Age: " + good.getAge());
        System.out.println("GoodStudent GPA: " + good.getGpa());

        System.out.println("\nAttempting to set invalid age and GPA...");
        good.setAge(-100);  // Triggers validation error
        good.setGpa(15.5);  // Triggers validation error

        // Data remains safe and unchanged.
        System.out.println("GoodStudent Age after invalid attempt: " + good.getAge());
        System.out.println("GoodStudent GPA after invalid attempt: " + good.getGpa());
    }
}