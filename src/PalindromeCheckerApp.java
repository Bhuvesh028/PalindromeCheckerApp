import java.util.Stack;

public class PalindromeCheckerApp {

    static class PalindromeChecker {


        public boolean checkPalindrome(String word) {
            if (word == null || word.isEmpty()) return false;

            Stack<Character> stack = new Stack<>();

            for (int i = 0; i < word.length(); i++) {
                stack.push(word.charAt(i));
            }

            String reversed = "";
            while (!stack.isEmpty()) {
                reversed += stack.pop();
            }

            return word.equals(reversed);
        }
    }

    public static void main(String[] args) {


        PalindromeChecker checker = new PalindromeChecker();


        String word = "deed";


        if (checker.checkPalindrome(word)) {
            System.out.println("The word \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The word \"" + word + "\" is NOT a Palindrome.");
        }

        System.out.println("Program executed successfully!");
    }
}