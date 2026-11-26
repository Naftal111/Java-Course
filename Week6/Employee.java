package Week6;

// This class demonstrates constructor chaining and the 'this' keyword.
public class Employee {

    // Private fields
    private int id;
    private String name;
    private double salary;
    private String department;

    // ===== CONSTRUCTOR 1: Master constructor (all arguments) =====
    public Employee(int id, String name, double salary, String department) {
        // 'this' distinguishes the field from the parameter.
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.department = department;
    }

    // ===== CONSTRUCTOR 2: No department specified =====
    public Employee(int id, String name, double salary) {
        // this() must be the first line; it calls Constructor 1.
        this(id, name, salary, "Unassigned");
    }

    // ===== CONSTRUCTOR 3: Only id and name =====
    public Employee(int id, String name) {
        // Chains to Constructor 2, which chains to Constructor 1.
        this(id, name, 25000.0);
    }

    // ===== METHODS =====
    public void giveRaise(double amount) {
        if (amount > 0) {
            this.salary += amount;
            System.out.println(name + " received a raise. New salary: " + this.salary);
        }
    }

    public void displayInfo() {
        System.out.println("ID: " + id + " | Name: " + name +
                " | Salary: " + salary + " | Dept: " + department);
    }
}