package Week5;

// Import ArrayList for the dynamic list.
import java.util.ArrayList;

// This program compares arrays and ArrayLists by implementing
// the same task (managing student names) using both data structures.
public class ArrayVsArrayList {

    public static void main(String[] args) {

        System.out.println("=== ARRAY vs ARRAYLIST COMPARISON ===\n");

        // ===== PART 1: ARRAY - FIXED SIZE =====
        System.out.println("--- ARRAY APPROACH ---");

        // Arrays have a fixed size that must be known at creation.
        String[] arrayStudents = new String[3];

        // Assign values by index.
        arrayStudents[0] = "Alice";
        arrayStudents[1] = "Bob";
        arrayStudents[2] = "Charlie";

        System.out.println("Array contents:");
        for (String name : arrayStudents) {
            System.out.println("  " + name);
        }

        System.out.println("Array length: " + arrayStudents.length);
        System.out.println("Cannot add a 4th element without creating a new array.\n");

        // ===== PART 2: ARRAYLIST - DYNAMIC SIZE =====
        System.out.println("--- ARRAYLIST APPROACH ---");

        // ArrayLists don't require a size; they grow dynamically.
        ArrayList<String> listStudents = new ArrayList<>();

        listStudents.add("Alice");
        listStudents.add("Bob");
        listStudents.add("Charlie");

        System.out.println("ArrayList contents:");
        for (String name : listStudents) {
            System.out.println("  " + name);
        }

        System.out.println("ArrayList size: " + listStudents.size());

        // Add a 4th student easily.
        listStudents.add("Diana");
        System.out.println("After adding Diana, size: " + listStudents.size());

        // Remove a student easily.
        listStudents.remove("Bob");
        System.out.println("After removing Bob, size: " + listStudents.size());
        System.out.println("Updated contents: " + listStudents + "\n");

        // ===== PART 3: TRADE-OFF SUMMARY TABLE =====
        System.out.println("=== TRADE-OFF COMPARISON ===");
        System.out.printf("%-18s| %-22s| %s%n", "Feature", "Array", "ArrayList");
        System.out.println("------------------|-----------------------|--------------------");
        System.out.printf("%-18s| %-22s| %s%n", "Size", "Fixed", "Dynamic");
        System.out.printf("%-18s| %-22s| %s%n", "Data types", "Primitives & Objects", "Objects only");
        System.out.printf("%-18s| %-22s| %s%n", "Syntax for length", ".length", ".size()");
        System.out.printf("%-18s| %-22s| %s%n", "Add element", "Assign by index", ".add()");
        System.out.printf("%-18s| %-22s| %s%n", "Remove element", "Manual shift", ".remove()");
        System.out.printf("%-18s| %-22s| %s%n", "Memory efficiency", "Higher", "Lower (overhead)");
        System.out.printf("%-18s| %-22s| %s%n", "Performance", "Faster access", "Slower access");
        System.out.printf("%-18s| %-22s| %s%n", "Best for", "Fixed-size data", "Changing-size data");

        // ===== PART 4: PRACTICAL DECISION GUIDE =====
        System.out.println("\n=== WHEN TO USE WHICH ===");
        System.out.println("Use ARRAY when:");
        System.out.println("  - The number of elements is known and fixed");
        System.out.println("  - You need maximum performance");
        System.out.println("  - You are storing primitives");

        System.out.println("\nUse ARRAYLIST when:");
        System.out.println("  - The number of elements may change");
        System.out.println("  - You need methods like add, remove, contains");
        System.out.println("  - You are storing objects");
    }
}