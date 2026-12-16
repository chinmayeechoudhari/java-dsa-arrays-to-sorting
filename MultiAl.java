import java.util.ArrayList;
import java.util.Scanner;

public class MultiAl {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        ArrayList<ArrayList<Integer>> list = new ArrayList<>();
        // initialisation
        for (int i = 0; i < 3; i++) {
            list.add(new ArrayList<>());
        }
        // add elements
        System.out.println("Enter the number of digits you want to enter in an array lists: ");
        for(int i = 0 ; i < 3 ; i++){
            for(int j = 0 ; j < 3 ; j++){
                list.get(i).add(input.nextInt());
                // it performs a chained method call that adds a user - input integer to a specific element whithin a list of lists(a list containing other list).
                // the code basically retrieves the sublist at index i and appends the integer entered by the user to that sublist .
            }
        }
        System.out.println(list);
    }

}
