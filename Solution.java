import java.util.Scanner;

public class Solution {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int[] marks = new int[6];
        System.out.println("Please enter 6 marks:");
        for (int i = 0; i < marks.length; i++) {
            marks[i] = input.nextInt();
        }

        System.out.println("\nRecorded Marks:");
        for (int mark: marks) {
            System.out.print(mark + " ");
        }
        System.out.println(); // for newline

        marks[0] = 100;
        System.out.println("Updated index 0 to 100.");

        int failCount = 0;
        double sum = 0;

        for (int mark : marks) {
            if (mark < 40) {
                failCount++;
            }
            sum += mark;
        }

        double average = sum / marks.length;

        System.out.println("--- Results ---");
        System.out.println("Number of students who failed: " + failCount);
        System.out.printf("Average mark: %.2f\n", average);

        input.close();

    }
}
