public class MaxIn2DArray {
    public static void main(String[] args) {
        int[][] arr = {
                { 3, 4, 5 },
                { 3, 4, 6, 7 },
                { 10, 100, 99 },
                { 1000 }
        };
        int ans = max(arr);
        System.out.println("The Maximimum element in the given 2-D Array is : " + ans);
    }

    static int max(int[][] arr) {
        int max = Integer.MIN_VALUE;
        // Integer.MIN_VALUE is a public static final constant defined 
        // in Java's Integer class that represents the smallest possible 
        // value an int can hold, which is -2147483648.
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                if (arr[row][col] > max) {
                    max = arr[row][col];
                }

            }
        }
        return max ; 
    }
}
// when we have to find the maximum value we will take INTEGER.min_value 
// when we have to find the minimum value we will take INTEGER.max_value