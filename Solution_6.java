public class Solution_6 {
    public static void main(String[] args) {
        // Use i >= 1 to ensure you get all 9 rows including the 1s
        for(int i = 9; i > 0; i--) {
            for(int j = 9; j > 0; j--) {
                // BUG FIXED: Print 'i' (the row number) instead of 'j'
                System.out.print(i);
            }
            System.out.println();
        }
    }
}
