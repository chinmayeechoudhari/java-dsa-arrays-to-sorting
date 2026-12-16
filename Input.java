import java.util.Scanner;

public class Input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter the numbers you want in the array : ");
        int[] arr = new int[5];
        for (int i = 0; i < arr.length; i++) {
            arr[i] = input.nextInt();
        }
        System.out.println("The Array : ");
        // for (int i = 0; i < arr.length; i++) {
        //     System.out.print(arr[i] + " ");
        // }
        for(int num : arr){
            System.out.println(num + " ");
        }
        // here num represents the elements of the array . 
        // so this means that for every element in the array print the element  .  
        input.close();
    }
}
