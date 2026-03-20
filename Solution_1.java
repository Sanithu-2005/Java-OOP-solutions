import java.util.Arrays;

public class Solution_1 {
    public static void main(String[] args) {
        String []  array = {"Alex", "Max", "Charlie", "Bob", "Ada", "Jim"};
        int index1 = 2;
        int index2 = 4;
        String temp = array[index1];
        array[index1] = array[index2];
        array[index2] = temp;
        System.out.println(Arrays.toString(array));
    }
}
