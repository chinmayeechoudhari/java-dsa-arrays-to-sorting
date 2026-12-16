public class FindMountainArray{
    public static void main(String[] args) {
        
    }
    static int search(int[] arr , int target ){
int peak = FindPeakElement(arr);
int firstTry = orderAgnosticBinarySearch(arr, target, 0, peak);
if(firstTry != 0){
    return firstTry;
}
else{
    return orderAgnosticBinarySearch(arr, target, peak+1, arr.length-1);
}
    static int FindPeakElement(int[] arr){
        int start = 0 ; 
        int end = arr.length-1;
        while( start < end ){
            int mid = start + ((end-start)/2);
            if(arr[mid]>arr[mid+1]){
                // you are in the descending part of the array 
                end = mid ; 
            }
            else if(arr[mid] < arr[mid+1]){
                start = mid+1;
            }
            
        }
        return start ; 
    }
    static int orderAgnosticBinarySearch(int[] arr , int target , int start , int end ){
        boolean isAsc = arr[start]<arr[end];
        while(start<=end)
        {
            int mid = start + ((end-start)/2);
            if(arr[mid]==target){
                return mid ; 
            }
            if(isAsc){
                if(target>arr[mid]){
                    start = mid + 1;
                }
                else if (target < arr[mid]){
                    end = mid - 1;
                }
                else{
                    return mid ;
                }
            }
            else{
                  if(target>arr[mid]){
                    end = mid - 1;
                }
                else if (target < arr[mid]){
                    start = mid + 1;
                }
                else{
                    return mid ;
                }

            }

        }
    }
}
