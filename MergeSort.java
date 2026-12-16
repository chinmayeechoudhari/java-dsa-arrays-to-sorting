import java.util.Arrays;
public class MergeSort {
    public static void main(String[] args) {
        int[] left = {2,5,8};
        int[] right = {1,3,6};
     
        System.out.println(Arrays.toString(mergesort(left , right )));
    }
   static int[]  mergesort(int[] leftarray , int[] rightarray){
   int[] merged = new int[leftarray.length+rightarray.length];
        int i = 0 ; 
        int j = 0 ; 
        int k = 0 ; 
        while(i<leftarray.length&&j<rightarray.length){
            if(leftarray[i]<rightarray[j]){
                merged[k] = leftarray[i];
                
                i++;
            }
            else{
                merged[k] = rightarray[j];
                
                j++;
            }
            k++;
        }
        while(i<leftarray.length){
            merged[k] = leftarray[i];
            i++;
            k++;
        }
        while(j<rightarray.length){
            merged[k] = rightarray[j];
            j++;
            k++;
        }
        return merged;
    }
}
