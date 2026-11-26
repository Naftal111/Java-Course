package Week10;

// This program reads a CSV file of student marks, uses a Map to process the data,
// and writes a summary report to a new text file.

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class DataProcessor {

    public static void main(String[] args) {

        // Key = Student Name, Value = Status (PASSED/FAILED)
        Map<String, String> results = new HashMap<>();

        String inputFile = "students.csv";
        String outputFile = "report.txt";

        double totalMarks = 0;
        int studentCount = 0;

        // ===== STEP 1: READ AND PROCESS THE CSV =====
        File file = new File(inputFile);

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNextLine()) {
                String line = scanner.nextLine().trim();

                // Skip blank lines.
                if (line.isEmpty()) {
                    continue;
                }

                // Example: "101,Alice,85" becomes ["101", "Alice", "85"]
                String[] parts = line.split(",");

                // Skip lines that don't have exactly 3 parts.
                if (parts.length != 3) {
                    System.out.println("Skipping malformed line: " + line);
                    continue;
                }

                String name = parts[1].trim();

                try {
                    int marks = Integer.parseInt(parts[2].trim());

                    totalMarks += marks;
                    studentCount++;

                    results.put(name, marks >= 50 ? "PASSED" : "FAILED");

                } catch (NumberFormatException e) {
                    // Skip only this line, not the whole file.
                    System.out.println("Skipping line with non-numeric marks: " + line);
                }
            }

        } catch (FileNotFoundException e) {
            System.out.println("Error: Input file not found: " + file.getAbsolutePath());
            return;
        }

        // ===== STEP 2: WRITE THE REPORT TO A NEW FILE =====
        try (PrintWriter writer = new PrintWriter(new FileWriter(outputFile))) {

            writer.println("=== EXAMINATION REPORT ===");
            writer.println("Total Students Processed: " + studentCount);

            // Guard against division by zero.
            if (studentCount > 0) {
                writer.printf("Class Average: %.2f%n", totalMarks / studentCount);
            } else {
                writer.println("Class Average: N/A");
            }

            writer.println("--------------------------");

            for (Map.Entry<String, String> entry : results.entrySet()) {
                writer.println("Student: " + entry.getKey() + " | Result: " + entry.getValue());
            }

            System.out.println("Data processing complete! Check " + outputFile + " for results.");

        } catch (IOException e) {
            System.out.println("Error writing report file: " + e.getMessage());
        }
    }
}
