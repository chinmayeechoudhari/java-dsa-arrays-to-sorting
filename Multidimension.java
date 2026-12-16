import java.util.Arrays;
import java.util.Scanner;

public class Multidimension {
    public static void main(String[] args) {
        /*
         * 7 8 9
         * 1 5 6
         * 1 0 9
         */
        int[][] arr = new int[3][3]; // storing with the new keyword where we firsly declare the array
        // in new int[row][columns] , adding number of rows is mandatory
        System.out.println(Arrays.toString(arr)); // the "Arrays.toString method for printing  1 - D array"
        // for loop method to print array 
        // for(int i = 0 ; i < arr.length ; i++){
        // System.out.println(arr[i] + " ");}
        int[][] arr2 = {
                { 1, 2, 3 },
                { 4, 5, 6 },
                { 6, 7, 8 }

        };
        System.out.println("Enter the digits to enter in a 2D array : ");
        Scanner input = new Scanner(System.in);
        int[][] arr21 = new int[3][3];
        // input of the 2D array
        for (int row = 0; row < arr21.length; row++) {
            // for each col in every row
            for (int col = 0; col < arr[row].length; col++) {
                arr[row][col] = input.nextInt();

            }
        }
        System.out.println("The Array : ");
        for (int row = 0; row < arr21.length; row++) {
             System.out.println(Arrays.toString(arr[row]));
            // for each col in every row
            // for (int col = 0; col < arr[row].length; col++) {
            //     System.out.print(arr[row][col] + " ");
            // }
            // System.out.println();
        }
        // this is how it can be printed using the for loop 
        // it can also be printed using the "Arrays.toString" method 
       
        input.close();
    }
}
