import java.util.Arrays;
public class BubbleSort {
    public static void main(String[] args) {
        int[] arr = {-3,0,-5,7,2};
        bubble(arr);
        System.out.println(Arrays.toString(arr));

    }

    static void bubble(int[] arr) {
        // run the steps n-1 times
        boolean swapped = false;
        for (int i = 0; i < arr.length; i++) {
            // for each step , max item will come at the end , so after one pass no need to
            // do comparison of the last item .
            for (int j = 0; j < arr.length - i - 1; j++) {
                // swap if the item is smalle than the previous item
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                    swapped = true;

                }

            }
            // if nothing is swapped in one pass that mean the array is already sorted and there is no need of sorting it again .
            if (!swapped) {
                break;

            }

        }
    }
}
