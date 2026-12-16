public class ColNoFixed {
    public static void main(String[] args) {
        int[][] arr = {
                { 1, 3, 6, 8 },
                { 3, 6 },
                { 4, 8, 9, 10 }
        };
        // printing the array using the for loop
        for (int row = 0; row < arr.length; row++) {
            for (int col = 0; col < arr[row].length; col++) {
                System.out.print(arr[row][col] + " ");
            }
            System.out.println();
        }
    }
}
