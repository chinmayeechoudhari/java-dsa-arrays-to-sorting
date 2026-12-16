import java.util.Arrays;

public class SearchInString {
    public static void main(String[] args) {
        String name = "Chinmayee";
        char target = 'n';
        System.out.println(search(name, target));
        System.out.println(Arrays.toString(name.toCharArray())
        );
        //Arrays.toString(name.toCharArray()) is used to print the char in the string in the form of array .
    }

    static boolean search(String s, char n) {
        if (s.length() == 0) {
            return false;
        }
        for (int i = 0; i < s.length(); i++) {
            if (n == s.charAt(i)) {
                return true;
            }
        }
        return false;
    }
}
