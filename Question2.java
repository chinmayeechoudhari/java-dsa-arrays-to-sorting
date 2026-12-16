public class Question2 {
    public static void main(String[] args) {
        int[][] accounts = { 
            {1,2,3},
            {3,2,1,4}
        };
        System.out.println("maximum wealth : " + maximumWealth(accounts));
    }

    static int maximumWealth(int[][] accounts){
    // person = rol;
    // account = col;
    int ans = Integer.MIN_VALUE;
    for(int person = 0 ; person < accounts.length ; person++ ){
        int sum = 0 ;
        for(int account = 0 ; account < accounts[person].length ; account++){
         sum += accounts[person][account];

        }
        // now we have sum of account sof person 
        // check with the overall ans
        if(sum > ans){
        ans =  sum; 
        }
    }
    return ans; 
  
    }
    }



