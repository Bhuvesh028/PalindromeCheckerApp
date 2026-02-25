public class PalindromeCheckerApp {
    static boolean isPalindrome(String str) {
        int start = 0;
        int end = str.length() - 1;

        while (start < end) {
            if (str.charAt(start) != str.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }

        return true;
    }

    public static void main(String[] args) {


        String input = "A man a plan a canal Panama";


        String normalized = input.replaceAll("\\s+", "").toLowerCase();


        if (isPalindrome(normalized)) {
            System.out.println("The phrase \"" + input + "\" is a Palindrome (case & space ignored).");
        } else {
            System.out.println("The phrase \"" + input + "\" is NOT a Palindrome (case & space ignored).");
        }

        System.out.println("Program executed successfully!");
    }
}
