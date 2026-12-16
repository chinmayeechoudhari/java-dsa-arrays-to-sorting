import java.util.Scanner;
public class LinearAearch {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr = new int[6];
        System.out.println("Enter your array : " );
        input(arr);
        System.out.println("Enter the element you want to search : ");
        int num = input.nextInt();
        linearSearch(arr, num);
    }

    static void input(int[] arr){
        for(int i = 0 ; i < arr.length ; i++){
            arr[i] = input.nextInt();
        }
    }
    static void linearSearch(int[] arr, int num){
        if(arr.length == 0 ){
        System.out.println("No Array");
        }
        boolean found = false;
        for(int i = 0 ; i < arr.length ; i++){
            if(arr[i] == num ){
                System.out.println("The number " + num + " lies on the index " + i );
                found = true;
            }
        }
        if(!found) {
            System.out.println("The number " + num + " was not found in the array.");
        }
    }
}
// Best case complexity of linear search is O(1) and O(n) where n is the soze of teh array
// linear seach says start searching from the first element till you find the targeted element.