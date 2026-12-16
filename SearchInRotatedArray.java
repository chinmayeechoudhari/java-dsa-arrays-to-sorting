public class SearchInRotatedArray {
    public static void main(String[] args) {
        // int[] arr = { 3,4,5,6,7,0,1,2} this is a rotated array
        // here , 7 is the pivot element and before and after its the ascending order ,
        // that is what we call it as a rotated array .
        // find pivot element
        // search in the first half - simple binary search - (0,pivot)
        // otherwise , search in the second half ( p+1, end )
    }

    public int search(int[]  arr , int target){
        int start = 0 ;
        int end = arr.length - 1 ;
        while (start<=end){
            int mid = start + ((end - start) / 2);
            if(arr[mid]== target){
                return mid ; 
            }
            if(arr[start] <= arr[mid]) { // that means the left half is sorted
                if(target >= arr[start] && target < arr[mid]){
                    end = mid - 1 ;
                }
                else{
                    start = mid + 1;
                }
            } else {
                // right half is sorted
                if(target > arr[mid] && target <= arr[end]){
                    start = mid + 1; 
                }
                else {
                    end = mid - 1 ; 
                }
            }
        }
        return -1;
    }
    }

