public class Solution_5 {
    public static void main(String[] args) {
        int[] runs = {05, 12, 28, 34, 47, 52, 65, 71, 80, 99};
        int target = 47;

        int low = 0;
        int high = runs.length - 1;
        int resultIndex = -1;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (runs[mid] == target) {
                resultIndex = mid;
                break; // Target found!
            } else if (runs[mid] < target) {
                low = mid + 1; // Look in the right half
            } else {
                high = mid - 1; // Look in the left half
            }
        }

        if (resultIndex != -1) {
            // Adding 1 to index because match numbers usually start at 1
            System.out.println("The batsman scored 47 runs in match number: " + (resultIndex + 1));
        } else {
            System.out.println("Score not found.");
        }
    }
}