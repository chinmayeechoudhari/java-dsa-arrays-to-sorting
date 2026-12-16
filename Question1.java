public class Question1 {
    // Q. Given an array nums of integers , return how many of them contain an even
    // number of digits.
    public static void main(String[] args) {
        int[] arr = { 12, 345, 2, 6, 7896 };
        int ans = EvenNoDigits(arr);
        System.out.println("Returning the count of numbers with even number of digits: " + ans);
    }

 
        // while the number becomes equal to zero there can be two conditions
        // to count the number of digits in the numbers
        // 1) count the no. of digits
        // 2) convert the given array into string and take the length .
   
    static int EvenNoDigits(int[] arr) {
        int count = 0;
        for (int num  = 0; num < arr.length; num++) {
            if (even(arr[num])) {
                count++;
            }
            /*
            i can also use the enhanced for loop here 
            which goes like , 
            for(int num : arr){
            [har ekk element num jo arr mein hai , uske liye loop chalao]
            if(even(arr)){
            count++;
            }
            }
         the Enhanced for loop directly gives you the element and not the index . 

            */
        }
        return count;

    }
    static int digits(int num){
        // to count the number of digits in a negative number it will have to be converted into positive first 
        if(num < 0 ){
            num = num * -1;
        }
        if(num == 0 ){
            return 1 ; 
        }
        int count = 0 ; 
        while(num > 0 ){
            count++;
            num = num / 10 ;  

        }
        return count ; 
    }
    static boolean even(int num){
        int numberOfDigits = digits(num);
        if(numberOfDigits % 2 == 0 ){
            return true ;
        }
        return false ;
    }

}
