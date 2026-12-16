public class FloorOfANumber {
    public static void main(String[] args) {
        /*
        FLOOR = greatest number that is smaller or equal to the target number .
        if i have an array = [2,3,5,9,14,16,18]
         if , i need to find floor of 15 
        that would be the greatest number which is smaller than or equal to the target number 15
        so , in the entire array , the greatest number smaller than or equal to 15 is 14 .
        FLOOR of 15 = 14 . 
        FLOOR = GREATEST ELEMENT SMALLER THAN OR EQUAL TO THE TARGET .*/
        
        int[] arr = {2,3,5,9,14,16,18};
        int target = 9 ;
        System.out.println("The Floor of the number " + target + " is = " + Floor(arr,target));
    }
    static int Floor(int[] arr , int target ){
        int start = 0 ; 
        int end = arr.length - 1 ; 
        while (start <= end){
            if(target < arr[0]){
                return -1;
            }
            int mid = start + ((end-start)/2);
            if(target > arr[mid]){
                start = mid + 1;
            }
            else if (target < arr[mid]){
                end = mid - 1 ; 
            }
            else{
                return arr[mid];
            }
        }
        return arr[end];
    }
}

