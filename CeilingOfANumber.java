public class CeilingOfANumber {
    public static void main(String[] args) {
        /*
         * if i have an array = [2,3,5,9,14,16,18]
         * ceiling of anumber is basically a smallest element in the array greater than
         * or equal to the
         * target element
         * so ,
         * Ceiling of a number = SMALLEST ELEMENT GREATER THAN OR EQUAL TO THE TRAGET
         * ELEMENT
         * suppose our target element = 14
         * then , ceiling of the number = 14
         * suppose our target element = 15
         * then , ceiling of the number = 16
         * so ,
         * STEP 1 = what is the target ?
         * STEP 2 = what are all the numbers greater than or equal to the target number
         * ?
         * STEP 3 = which is the smallest number of out the numbers greater than the
         * target number ?
         * 
         */
        int[] arr = { 2, 3, 5, 9, 14, 16, 18 };
        int target = 9;
        System.out.println("The Ceiling of the number " + target + " is = " + Ceiling(arr, target));
    }

    static int Ceiling(int[] arr, int target) {
        //what if the target is greater than the greatest number in the array 
        if(target > arr[arr.length-1] ){
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + ((end - start) / 2);
            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                return arr[mid];
            }
        }
        return arr[start];

    }
}
