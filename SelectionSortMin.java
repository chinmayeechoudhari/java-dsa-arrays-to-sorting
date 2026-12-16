import java.util.Arrays;
public class SelectionSortMin {
    public static void main(String[] args){
int[] arr = {4,5,1,2,3};
SelectionSort(arr);
System.out.println(Arrays.toString(arr));
    }
    static void SelectionSort(int[] arr){
// this is for the minimum element approach 
// where we are going to swap for the first occurences 
int n = arr.length; 
for(int i = 0 ; i < n-1 ; i++){
    int min = 0;
    // inner loop for finding the element for the chosen position of outer loop
    for(int j = i+1 ; j<n;j++){
        if(arr[min]>arr[j]){
            min = j ;
        }
    }
    int temp = arr[min];
    arr[min] = arr[i];
    arr[i] = temp;
}
    }
}
