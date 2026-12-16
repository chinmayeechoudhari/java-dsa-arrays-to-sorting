public class OrderAgnosticBinarySearch {
    public static void main(String[] args) {
        /*
         * generally in binary search the arrays are in ascending order
         * but what if we dont know whether the array is in ascending order or
         * descending order , in that case we use ORDER AGNOSTIC binary search
         * arr = [ 90,75,18,12,6,4,3,1]
         * lets say our target element is 75
         * then , here as we can see that the array is in DESCENDING ORDER
         * we will follow the rule stating that if the
         * target element > middle element => left
         * so end will be updated to m-1
         * and if the
         * target element < middle element => right
         * so start will be updated to middle + 1
         * and for the ASCENDING ORDER , we had discussed the rules .
         */
        // int[] arr = { 90, 75, 18, 12, 6, 4, 3, 1 }; //DESCENDING ARRAY
        int[] arr = { 1,3,4,6,12,18,75,90}; //ASCENDING ARRAY 
        int target =90;
        int ans = binarySearch(arr, target);
        System.out.println("The target element lies on the index : " + ans);
    }

    static boolean isAsc(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        if (arr[start] < arr[end]) {
            return true;
        }
        return false;
    }

    static int binarySearch(int[] arr, int target) {
        if (arr.length == 0) {
            return -1;
        }
        int start = 0;
        int end = arr.length - 1;

        if (isAsc(arr)) {

            while (start <= end) {
                int mid = start + ((end - start) / 2);
                if (target > arr[mid]) {
                    start = mid + 1;
                } else if (target < arr[mid]) {
                    end = mid - 1;
                } else {
                    return mid;
                }
            }
        } else {
            while (start <= end) {
                int mid = start + ((end - start) / 2);
                if (target > arr[mid]) {
                    end = mid - 1;
                } else if (target < arr[mid]) {
                    start = mid + 1;
                } else {
                    return mid;
                }
            }

        }
        return -1;
    }
}
