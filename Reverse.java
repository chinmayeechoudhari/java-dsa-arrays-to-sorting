import java.util.Arrays;
public class Reverse {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 6, 7 };
        System.out.println("The Reversed Array : " + Arrays.toString(reverse(arr)));
    }

    static int[] reverse(int[] arr) {
        int start = 0;
        int end = arr.length - 1;
        for (; start < end; start++, end--) {
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }
        return arr ;
    }
}
/* the reverse array code can also be written using the while loop in this form :
static int[] reverse(int[] arr){
while(start < end){
int temp = arr[start];
arr[start] = arr[end];
arr[end] = temp ; 
start++
end--
}
return arr ; 
}

*/
