public class Max {
    public static void main(String[] args) {
        int[] arr = { 1, 3, 5, 78, 100 };
        System.out.println("The Maximum value : " + max(arr));
        System.err.println("The Maximum vale in the range from index 0 to index 2 :  " + (maxRange(arr, 0, 2)));
    }

    static int max(int[] arr) {
        if(arr.length == 0 ){
            return -1;
        }
        int max = arr[0];
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
        }
        return max;
    }

    static int maxRange(int[] arr, int start, int end) {
        if(end > start){
            return -1 ; 
        }
        if(arr==null){
            return -1;        }
        int maxVal = arr[start];
        for (int i = start; i < end; i++) {
            if (arr[i] > maxVal) {
                maxVal = arr[i];
            }
        }
        return maxVal;
    }
}
