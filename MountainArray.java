public class MountainArray {
    // HAD RUN THIS ON LEETCODE 
    public static void main(String[] args) {
        // if arr = [ 1 , 2 , 3 ,5 , 7, 6, 3 ,2 ]
        // find the largest number , the peak in the mountain array .
    int[] arr = {1 , 2 , 3 ,5 , 7, 6, 3 ,2};
    System.out.println(peakIndexInMountainArray(arr));
    }
    public static int peakIndexInMountainArray(int[] arr){
    int start = 0 ; 
    int end = arr.length - 1 ; 
    while ( start < end ){
        // not added start <= end , "=" because start==end will be the loop breaking condition 
        int mid = start +((end-start)/2);
        if(arr[mid] > arr[mid+1]){
            // that means you are in the descneding portion
            // this may be the ans but first we will have to check in left 
            end = mid ;
        }
        else if( arr[mid] < arr[mid+1]){
            // that means you are in the ascending portion 
            start = mid + 1 ; 
            // because we know that mid +1 element > mid element 

        }
    }
    // in the end start==end will be pointing to the largest number 
    // because of the two checks above 
    // start and end are always trying to find max element in the above two checks 
    // hence , when they are pointing to just one element , that is the max one that is what the checks say 
    // at every point of time for start and end , tehy have the best possible answer till that time 
    // and we are saying that only one item is remaining , hence cuz of above line that is the best possible ans 
return start ;   
}
}
