public class PositionOfanElementOnAnInfiniteMembersArray {
    public static void main(String[] args) {
        // VERY IMPORTANT QUESTION 
        // find the position of an element in an array of infinite numbers
        /*
         * suppose our array is
         * arr = [ 2,3,4,6,7,8,10,11,12,15,20,23,30]
         * target = 15
         * BINARY SEARCH IS ALWAYS PREFERRED WHEN THERE IS A SORTED ARRAY
         * so baiscally i will take one size after every step
         * we will be doubling the size od the array and apply binary search again and
         * that will be for log N times
         * so basically if i take a size of 2 initially , then i'll search from index 0
         * to 1
         * DOUBLE , search from index 2 to 5 that is 4 members
         * DOUBLE , search from index 6 to 11 that is 8 members .
         * and so on and this we will do for LOG N times .
         * so find start and end, apply binary search .
         * DOUBLING THE SIZE - FINIDNG TEH RANEG - APPLY BINARY SEARCH
         */// starting with the size of 2
        int[] arr = { 3, 5, 7, 9, 10, 90, 100, 130, 140, 160, 170 };
        int target = 100;
        System.out.println(ans(arr, target));

    }

    static int ans(int[] arr, int target) {
        // first find range
        // first start with a box size of 2
        int start = 0;
        int end = 1;
        // condition for checking if the target is greater than the end
        while (target > arr[end]) {
            int new_start = end + 1;
            // double the box value
            // end = previous end + size of the box * 2
            // size of the array can be represented with the help of start and end
            // with the formula = end - start + 1
            int new_end = end + (end - start + 1) * 2;
            if (new_end >= arr.length - 1) {
                new_end = arr.length - 1;
            }

            start = new_start;
            end = new_end;
            if (end == arr.length - 1) {
                break;
            }
        }
        return binarySearch(arr, target, start, end);

    }

    static int binarySearch(int[] arr, int target, int start, int end) {
        while (start <= end) {
            // find the middle element
            // mid = start + ((end - start)/2) , because if we use mid = ( start + end )/2
            // it might generate an error
            int mid = start + ((end - start) / 2);
            if (target > arr[mid]) {
                start = mid + 1;
            } else if (target < arr[mid]) {
                end = mid - 1;
            } else {
                return mid;
            }
        }
        return -1;
    }
}