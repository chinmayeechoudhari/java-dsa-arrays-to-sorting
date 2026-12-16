public class FindPivot {
    public static void main(String[] args) {
        // we have to find the number of rotation counts done in the sorted rotated
        // array
        // if int[] arr = {4,5,6,7,0,1,2,3}
        // pivot is basically the index of the largets element .
        // the number of roation count in a rotated sorted array will be equal to pivot
        // + 1 .
        // so NUMBER OF ROTATION = PIVOT + 1;
        // MINIMUM ELEMENT INDEX IN A ROTATED SORTED ARRAY = PIVOT + 1;

    }

    public int findPivot(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        while (start <= end) {
            int mid = start + ((end - start) / 2);
            // first condition if the mid value is pivot
            if (mid < end && arr[mid] > arr[mid + 1]) {
                return mid;
            }
            // case 2 : when the value before the mid value is pivot
            // when before make sure the mid is greater than the start
            if (arr[mid] < arr[mid - 1] && mid > start) {
                return mid - 1;
            }
            // case 3 : when the value after the mid value is pivot
            // when after make sure the mid is gretaer than the start
            if (arr[mid] < arr[mid + 1] && mid > end) {
                return mid + 1;
            }
            // left half is sorted so pivot must be on the left
            if (arr[start] <= arr[mid]) {
                start = mid + 1;
            } else {
                // pivot is on the left
                end = mid - 1;
            }

        }
        return -1;
    }
}
