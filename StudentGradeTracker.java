import java.util.*;

public class StudentGradeTracker {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ArrayLists to store student names and marks
        ArrayList<String> names = new ArrayList<>();
        ArrayList<Integer> marks = new ArrayList<>();

        // Taking input: number of students
        System.out.print("Enter number of students: ");
        int n = sc.nextInt();

        // Loop to input student details
        for (int i = 0; i < n; i++) {
            System.out.print("\nEnter name: ");
            names.add(sc.next());   // Store name

            System.out.print("Enter marks: ");
            marks.add(sc.nextInt()); // Store marks
        }

        // Initialize variables for calculations
        int sum = 0;
        int max = marks.get(0); // Assume first element as max
        int min = marks.get(0); // Assume first element as min

        // Loop to calculate sum, highest and lowest marks
        for (int m : marks) {
            sum += m; // Add marks to sum

            if (m > max) 
                max = m; // Update max if current mark is greater

            if (m < min) 
                min = m; // Update min if current mark is smaller
        }

        // Calculate average marks
        double avg = (double) sum / n;

        // Display formatted summary report
        System.out.println("\n========== STUDENT SUMMARY REPORT ==========");
        System.out.printf("%-10s %-10s %-10s\n", "Name", "Marks", "Grade");
        System.out.println("--------------------------------------------");

        // Loop to display each student's data with grade
        for (int i = 0; i < n; i++) {
            int m = marks.get(i);
            String grade;

            // Assign grade based on marks
            if (m >= 90) 
                grade = "A";
            else if (m >= 75) 
                grade = "B";
            else if (m >= 50) 
                grade = "C";
            else 
                grade = "Fail";

            // Print formatted row
            System.out.printf("%-10s %-10d %-10s\n", names.get(i), m, grade);
        }

        // Display summary statistics
        System.out.println("--------------------------------------------");
        System.out.printf("Average Marks : %.2f\n", avg);
        System.out.println("Highest Marks : " + max);
        System.out.println("Lowest Marks  : " + min);
        System.out.println("Total Students: " + n);
        System.out.println("============================================");

        // Close scanner
        sc.close();
    }
}