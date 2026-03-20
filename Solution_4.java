import java.util.Scanner;

public class Solution_4 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Initialize the 2D array: 5 rows (students) and 3 columns (subjects)
        double[][] marks = new double[5][3];
        String[] subjects = {"SD2", "Web", "Maths"};

        // Input Phase: Nested loops to fill the table
        for (int i = 0; i < 5; i++) {
            System.out.println("Enter marks for Student " + (i + 1) + ":");
            for (int j = 0; j < 3; j++) {
                System.out.print("  " + subjects[j] + ": ");
                marks[i][j] = input.nextDouble();
            }
            System.out.println(); // Formatting
        }

        // Processing and Output Phase
        System.out.println("--- Results ---");
        for (int i = 0; i < 5; i++) {
            double sum = 0;
            for (int j = 0; j < 3; j++) {
                sum += marks[i][j];
            }
            double average = sum / 3;
            System.out.printf("Student %d Average: %.2f%n", (i + 1), average);
        }

        input.close();
    }
}
