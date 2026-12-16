import java.util.Arrays ; 
public class MergeSortRecursive {
    public static void main(String[] args) {
        int[] arr = {8,3,4,12,5,6};
        arr = mergesort(arr);
        System.out.println(Arrays.toString(arr));
    }
    static int[] mergesort(int[] arr){
        // base case 
        if(arr.length==1){
            return arr;
        }
        // find the middle 
        int mid = arr.length / 2 ; 
        // create left and right arrays 
        int[] left = new int[mid];
        int[] right = new int[arr.length-mid];
        // copy those arrays accordingly 
        for(int i = 0 ; i < mid ; i++){
            left[i] = arr[i];
        }
        for(int i = mid ; i < arr.length ; i++){
            right[i-mid] = arr[i];
        }
        // recursive calls 
        left = mergesort(left);
        right = mergesort(right);

        // merge the sorted halves 
        return merge(left , right);
    }

    static int[] merge (int[] left , int[] right ){
        int[] merged = new int[left.length +right.length];
        int i = 0 ; 
        int j = 0 ; 
        int k = 0 ; 
        while(i < left.length && j < right.length){
            if(left[i]<right[j]){
                merged[k]=left[i];
                i++;
            }
            else{
                merged[k]=right[j];
                j++;
            }
            k++;
        }
        while(i < left.length){
            merged[k] = left[i];
            i++;
            k++;
        }
        while(j < right.length){
            merged[k] = right[j];
            j++;
            k++;
        }
        return merged ;
    }
}
