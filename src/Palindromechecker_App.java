
public class Palindromechecker_App {


    private static final String APP_NAME = "Palindrome Checker App";
    private static final String APP_VERSION = "Version 1.0";

    public static void main(String[] args) {
        String word = "madam";

        System.out.println("Palindrome Checker App - UC2");
        System.out.println("---------------------------------");
        System.out.println("Given Word: " + word);

        // Check if the word is a palindrome
        boolean isPalindrome = true;

        // Using for loop (only till half of the string length)
        for (int i = 0; i < word.length() / 2; i++) {

            if (word.charAt(i) != word.charAt(word.length() - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Print result using if-else
        if (isPalindrome) {
            System.out.println("Result: The given word is a Palindrome.");
        } else {
            System.out.println("Result: The given word is NOT a Palindrome.");
        }

        System.out.println("\nProgram executed successfully.");
    }
}