import java.util.*;
public class Solution_3 {
    public static void main(String[] args) {
        int [] numbers = {2,3,4,5,6,7,8,9};
        int [] even = {};
        for (int number : numbers) {
            if (number%2==0) {
                System.out.println(number);
            }

        }

        for (int i = 0; i < numbers.length; i++) {
            int doubled = numbers[i] * 2;

            // Check if 'doubled' exists in the array
            for (int j = 0; j < numbers.length; j++) {
                if (numbers[j] == doubled) {
                    System.out.print(numbers[i] + " ");
                    break;
                }

            }
        }


    }

}
