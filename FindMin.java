public class FindMin {
    public static void main(String[] args) {
        int[] arr = { 18,19,20,-4,9,0};
        System.out.println("Finding the minimum element in the Array .");
        System.out.println("The smallest element in the given Array is " + min(arr) );
    }
    static int min(int[] arr){
        int min = arr[0] ; 
        for(int i = 1 ; i < arr.length ; i++){
            if(arr[i] < min){
                min = arr[i];
              }
        }
        return min ; 
    }
}
