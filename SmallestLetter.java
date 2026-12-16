public class SmallestLetter {
    //smallest letter greater than the target . 
    // it is same as the ceiling of teh floor , only difference is when the target element is greater than the last element 
    // it will wrap around and return the first element . 
    
    public static void main(String[] args) {
        char[] arr = {'a','b','c','e'};
        // character arry is written in single inverted comma 
        char target = 'c';
        System.out.println("The smallest letter greater than the target "+ target + " is = " + smallestLetter(arr,target));
    }
    static char smallestLetter(char[] arr , char target){
        int start = 0 ; 
        int end = arr.length - 1 ; 
      
        while(start<=end){
            int mid = start + ((end-start)/2);
            if(target>=arr[mid]){
                start = mid + 1;
            }
            else if (target<arr[mid]){
                end = mid - 1; 
            }
            
        }
        return arr[start % arr.length]; 
    }
}
