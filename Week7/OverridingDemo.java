package Week7;

// ============================================================
// SUPERCLASS
// ============================================================
class Employee {
    // Protected fields
    protected String name;
    protected double baseSalary;

    // Constructor
    public Employee(String name, double baseSalary) {
        this.name = name;
        this.baseSalary = baseSalary;
    }

    // Method to calculate salary.
    public double calculateSalary() {
        return baseSalary;
    }

    // Method to display info.
    public void displayInfo() {
        System.out.println("Name: " + name);
        System.out.println("Base Salary: KSh " + baseSalary);
    }
}

// ============================================================
// SUBCLASS
// ============================================================
class Manager extends Employee {
    // A field unique to Manager.
    private double bonus;

    // Constructor
    public Manager(String name, double baseSalary, double bonus) {
        super(name, baseSalary); // Call the Employee constructor
        this.bonus = bonus;
    }

    // OVERRIDING calculateSalary.
    // @Override tells the compiler we intend to override.
    @Override
    public double calculateSalary() {
        // Use 'super' to call the parent's version.
        double base = super.calculateSalary();
        return base + bonus;
    }

    // OVERRIDING displayInfo.
    @Override
    public void displayInfo() {
        super.displayInfo(); // Parent's info first

        // Then Manager-specific information.
        System.out.println("Bonus: KSh " + bonus);
        System.out.println("Total Salary: KSh " + calculateSalary());
    }
}

// ============================================================
// MAIN CLASS
// ============================================================
// This program demonstrates Method Overriding and the 'super' keyword.
public class OverridingDemo {

    public static void main(String[] args) {

        // Create a regular Employee.
        Employee emp = new Employee("Alice", 50000);
        System.out.println("=== EMPLOYEE ===");
        emp.displayInfo();
        System.out.println("Calculated Salary: " + emp.calculateSalary());

        System.out.println();

        // Create a Manager.
        Manager mgr = new Manager("Bob", 80000, 20000);
        System.out.println("=== MANAGER ===");
        mgr.displayInfo();
        System.out.println("Calculated Salary: " + mgr.calculateSalary());
    }
}
