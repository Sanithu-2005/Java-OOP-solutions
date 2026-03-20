import java.util.Arrays;
import java.util.Scanner;

public class Solution_2 {
    public static void main(String[] args) {
        try{
        double[] numbers = {1.1, 2.2, 3.3, 4.4, 5.5, 6.6, 7.7, 8.8, 9.9, 10.1};
        Scanner input = new Scanner(System.in);
        System.out.println("Please enter i:");
        int i = input.nextInt();

        System.out.println("Please enter j:");
        int j = input.nextInt();

        if (i >= 0 && i < 10 && j >= 0 && j < 10) {
            double temp = numbers[i];
            numbers[i] = numbers[j];
            numbers[j] = temp;}
        System.out.println("Array after swap: " + Arrays.toString(numbers));}

        catch (Exception e) {
            System.out.println(e);
        }


    }
}
