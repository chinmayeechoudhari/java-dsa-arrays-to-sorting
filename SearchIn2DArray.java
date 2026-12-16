import java.util.Arrays;

public class SearchIn2DArray {
    public static void main(String[] args) {
        int[][] arr = {
                { 2, 3, 4 },
                { 18, 19, 30, 12 },
                { 34, 56, 78, 90 },
                { 18, 30 }
        };
        int target = 34;
        int[] ans = search(arr, target);
        System.out.println(Arrays.toString(ans));
    }

    static int[] search(int[][] arr, int target)
    // int returns the value while void does not return the value
    {
        // we have to make two for loops one of row and inside that we have column loop
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] == target) {
                    return new int[] { row, col };
                }
            }
        }
        return new int[] { -1, -1 } ;
    }
}
