import java.util.Scanner;

public class SearchInRange {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        int[] arr = { 18, 12, -7, 3, 14, 28 };
        System.out.println("Enter the element you want to search : ");
        int element = input.nextInt();
        System.out.println("Enter the range in which you want to search that element : ");
        int start = input.nextInt();
        int end = input.nextInt();
        LinearSearchRange(arr, element, start, end);

    }

    static void LinearSearchRange(int[] arr, int target, int start, int end) {
        if (arr.length == 0) {
            System.out.println("No Array");
        } else if (start > end) {
            System.out.println("Invalid Range");
        } else {
            boolean found = false;
            for (int i = start; i < end; i++) {
                if (arr[i] == target) {
                    found = true;
                    System.out.println("The number " + target + " lies on the index " + i);
                }
            }
            if (!found) {
                System.out.println("The number " + target + " is not present in the targeted range you entered .");
            }
        }
    }
}
