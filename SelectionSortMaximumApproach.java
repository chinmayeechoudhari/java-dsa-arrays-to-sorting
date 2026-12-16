import java.util.Arrays;

public class SelectionSortMaximumApproach {
    public static void main(String[] args) {
        int[] arr = { 4, 5, 1, 2, 3 };
        selectionSort(arr);
        System.out.println(Arrays.toString(arr));

        ;
    }

    static void selectionSort(int[] arr) {
        // find the maximmum array in every pass of n array and then
        // after finding the max echange it with the respective position
        int n = arr.length;
        // this is the maximum element approach 
        // i represent the last index of the unsorted array 
        for(int i = n-1 ;  i > 0 ; i--){
            int max = 0 ;
            for(int j = 1 ; j <= i ; j++){
                if(arr[max]<arr[j]){
                    max = j;
                }
            }
            int temp = arr[max];
            arr[max] = arr[i];
            arr[i] = temp;
        }
                }
            }
