
/*
Q] Find first and last position of the sorted array. (facebook question)

int[] arr = {5,7,7,7,7,8,8,10};

1) find first occurrence of 7

2) with the help of binary search the
first index returned will be index 3 = 7 ; as mid will be index 3 = 7.

after i find out the mid , which is index 3 = 7 , so now whenever we are targeting for the first occurrence
we will apply binary search on the first half also again.

like out of {5,7,7,7,7,8,8,10}, mid is index 3 = 7

it may be possible a 7 is before the mid also.

so for the first half we will apply binary search again , with end = mid - 1 ;

Similarly when i am searching for last occurrence i will apply binary search again for the later half
by changing start = mid + 1 ;

again it will work the same way and at a particular point the loop will break as the condition will be violated.

the answer here should be = [1,4]
///VERY IMPORTANT OOPS CONCEPT IS ALSO CPVERED IN THIS CODE , WHEN YOU REVISE COPY PASTE THE CODE TO GPT AND ASK IT TO EXPLAIN THE OOPS CONCEPT 
/// IT IS BASED ON STATIC AND NON-STATIC .
*/

import java.util.Arrays;

public class FirstandLastPosition {

    public static void main(String[] args) {

        int[] nums = {5,7,7,7,7,8,8,10};

        FirstandLastPosition obj = new FirstandLastPosition();

        System.out.println(Arrays.toString(obj.searchRange(nums,7)));

    }

    public int[] searchRange(int[] nums, int target) {

        int[] ans = {-1, -1};

        // check for the first occurrence of target first
        ans[0] = search(nums, target, true);
        if (ans[0] != -1){
        ans[1] = search(nums, target, false);
        }

        return ans;

    }

    // this function returns the index value of the target
    int search(int[] nums, int target, boolean findStartIndex) {

        int ans = -1;

        int start = 0;
        int end = nums.length - 1;

        while (start <= end) {

            int mid = start + ((end - start) / 2);

            if (target > nums[mid]) {
                start = mid + 1;
            }
            else if (target < nums[mid]) {
                end = mid - 1;
            }
            else {

                // potential answer found
                ans = mid;

                if (findStartIndex) {
                    end = mid - 1;
                }
                else {
                    start = mid + 1;
                }

            }

        }

        return ans;
    }
}
