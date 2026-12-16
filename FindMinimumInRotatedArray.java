public class FindMinimumInRotatedArray {
    public static void main(String[] args){
// https://leetcode.com/problems/find-minimum-in-rotated-sorted-array/
    }
    public int findMin(int[] nums){
        int start = 0 ;
        int end = nums.length - 1;
        // start==end will not work here 
        while(start<end){
            int mid = start + ((end-start)/2);
            if(nums[mid]>nums[end])
            {
                // means the min element is at the right  half 
                start = mid + 1 ;
            }
            // otherwise the minimum is in the left half 
            else{
                end = mid ;
            }
        }
        return nums[start] ;
    }
}
