public class BinarySearch {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 6, 9, 11, 12, 14, 20, 36, 28 };
        int ans = binarySearch(arr, 36);
        System.out.println("The element you searched for lies on the index : " + ans);
        // find whether 36 exists in the target or not
        /*
         * algorithm
         * =
         * find the middle element
         * target > mid => search in the right else search in the left
         * if middle element == target element then we get the ans itself
         * - middle element = (start index + end index) / 2
         * - checking whether the targeted element is greater , equal or less than the
         * middle element .
         * -targeted element = 36
         * - here , the middle element = 0 + 9 / 2 = 4.5
         * that is 4th index which is 11
         * targeted element is 36 which is greater than the middle element hence we will
         * be searching in the right
         * start and end indexes would be updated to start = 4+1 and end = end
         * then again doing the whole procedure ,
         * now the middle element = (start index of right + end index)/2 = 5 + 9 / 2 = 7 
         *  7th index means the middle element is 20 , 
         * again , targeted element 36 is greater than the middle element so will be searching in the right 
         * updated start index = 7  and end index = 9 
         * middle element = 7 + 9 / 2 = 8 
         * 8th element is 36 == targeted element 
         * BINARY SEARCH COMPLETED !
         */

    }
    // return the index 
    static int binarySearch(int[] arr , int target ){
int start = 0 ; 
int end = arr.length-1; 
while(start <= end){
    // int mid = (start+end)/2; might be possible that the start + end we are doing exceeds the range of integer in java , in that case we can get an error .
    int mid = start + ((end - start) / 2);
    if( target < arr[mid]){
        end = mid - 1 ; }
    else if ( target > arr[mid]){
        start = mid + 1;
    }
    else{
        return mid ; 
    }
    
}
return -1;

    } 
}
