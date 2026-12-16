import java.util.Arrays;

public class Swap {
    public static void main(String[] args) {

        int[] arr = { 1, 23, 45, 100 };
        System.out.println("Before : " + Arrays.toString(arr));
        
        swap(arr, 1, 3);
        
        System.out.println("After : " + Arrays.toString(arr));
        
    }

    static void swap(int[] arr, int index1, int index2) {
        int temp = arr[index1];
        arr[index1] = arr[index2];
        arr[index2] = temp;
    }

}
