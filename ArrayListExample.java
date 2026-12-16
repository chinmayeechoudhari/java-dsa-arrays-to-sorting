import java.util.Scanner;
import java.util.ArrayList;


public class ArrayListExample {
    // if there is a question where in you are asekd to input any no. of digits in an array . 
    // it is similar to vectors in cpp  
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        //Syntax
        ArrayList<Integer> list  = new ArrayList<>(3);
        System.out.println("Enter the numbers you want to input in an array : ");
        for(int i = 0 ; i < 3 ; i++){
            list.add(input.nextInt());
        }
        // print the list using for loop
        for(int i = 0 ; i < 3 ; i++){
            System.out.print(list.get(i) + " ");
        }
        // we can input any number of digits in an Array List irrespective of the initial capacity being declared .
// list.add(67);
// list.add(78);
// list.add(12);
// list.add(90);
// System.out.println(list);
// System.out.println(list.contains(12));

// list.set(0, 99);
// System.out.println(list);
// list.remove(2);
// System.out.println(list);
// //printing the array list
    }
}

