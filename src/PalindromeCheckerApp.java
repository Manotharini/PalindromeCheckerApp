import java.util.Stack;

public class PalindromeCheckerApp {

    public static void main(String[] args){
        uc1WelcomeMessage();
        uc2HardcodedPalindromeResult();
        uc3StringReversePalindromeCheck();
        uc4CharArrayPalindromeCheck();
        uc5StackPalindromeCheck();
    }

    // UC1: Application Entry & Welcome Message
    static void uc1WelcomeMessage(){
        System.out.println("Welcome to Palindrome Checker");
        System.out.println();
    }

    // UC2: Print a Hardcoded Palindrome Result
    static void uc2HardcodedPalindromeResult(){
        String word = "madam";
        System.out.println("UC2 Result:");
        System.out.println(word + " is a Palindrome");
        System.out.println();
    }

    // UC3: Palindrome Check Using String Reverse
    static void uc3StringReversePalindromeCheck(){
        String word = "madam";
        String reversed = new StringBuilder(word).reverse().toString();

        System.out.println("UC3 Result:");

        if(word.equals(reversed)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
        System.out.println();
    }

    // UC4: Character Array Based Palindrome Check
    static void uc4CharArrayPalindromeCheck(){
        String word = "madam";
        char[] chars = word.toCharArray();

        int start = 0;
        int end = chars.length - 1;
        boolean isPalindrome = true;

        while(start < end){
            if(chars[start] != chars[end]){
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        System.out.println("UC4 Result:");

        if(isPalindrome){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        System.out.println();
    }

    // UC5: Stack-Based Palindrome Checker
    static void uc5StackPalindromeCheck(){
        String word = "madam";
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < word.length(); i++){
            stack.push(word.charAt(i));
        }

        String reversed = "";

        while(!stack.isEmpty()){
            reversed = reversed + stack.pop();
        }

        System.out.println("UC5 Result:");

        if(word.equals(reversed)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}