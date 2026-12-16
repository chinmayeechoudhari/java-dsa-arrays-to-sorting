import java.util.Arrays;
public class SelectionSortMax {
    public static void main(String[] args) {
        int[] arr = { 4,5,1,2,3};
        SelectionSort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static void SelectionSort(int[] arr){
        // outer loop
        // outer loop = kis position ko aj permanently sahi krna hai 
        // max element approach mai hum last index ke position ke liye dhundna chalu krenge 
        int n = arr.length;
        for(int i = n-1; i > 0 ; i--){
            int max = 0 ;
            // searching for the max element for the chosen position by outer loop 
            // 0th index ko comparison ke liye rkha hai 
            // inner loop = jo position outer loop ne chuni hai uske liye max element dhundo 
            for(int j = 1 ; j <= i; j++ ){
                if(arr[max]<arr[j]){
                    max = j ;
                    // position allotment done 
                }
            }
            // swapping is done in the outer loop because we had chosen the element to be replaced in the outer loop
            int temp = arr[max];
            arr[max] = arr[i];
            arr[i] = temp;
        } 
    }
}
