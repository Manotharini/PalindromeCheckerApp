import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;
import java.util.Deque;
import java.util.ArrayDeque;

public class PalindromeCheckerApp {

    public static void main(String[] args){
        uc1WelcomeMessage();
        uc2HardcodedPalindromeResult();
        uc3StringReversePalindromeCheck();
        uc4CharArrayPalindromeCheck();
        uc5StackPalindromeCheck();
        uc6QueueStackPalindromeCheck();
        uc7DequePalindromeCheck();
        uc8LinkedListPalindromeCheck();
        uc9RecursivePalindromeCheck();
        uc10CaseInsensitiveSpaceIgnoredPalindrome();
        uc11ObjectOrientedPalindromeService();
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

        System.out.println();
    }

    // UC6: Queue + Stack Based Palindrome Check
    static void uc6QueueStackPalindromeCheck(){
        String word = "madam";

        Stack<Character> stack = new Stack<>();
        Queue<Character> queue = new LinkedList<>();

        for(int i = 0; i < word.length(); i++){
            stack.push(word.charAt(i));
            queue.add(word.charAt(i));
        }

        boolean isPalindrome = true;

        while(!stack.isEmpty()){
            if(stack.pop() != queue.remove()){
                isPalindrome = false;
                break;
            }
        }

        System.out.println("UC6 Result:");

        if(isPalindrome){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        System.out.println();
    }

    // UC7: Deque-Based Optimized Palindrome Checker
    static void uc7DequePalindromeCheck(){
        String word = "madam";
        Deque<Character> deque = new ArrayDeque<>();

        for(int i = 0; i < word.length(); i++){
            deque.addLast(word.charAt(i));
        }

        boolean isPalindrome = true;

        while(deque.size() > 1){
            if(deque.removeFirst() != deque.removeLast()){
                isPalindrome = false;
                break;
            }
        }

        System.out.println("UC7 Result:");

        if(isPalindrome){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        System.out.println();
    }

    // UC8: Linked List Based Palindrome Checker
    static void uc8LinkedListPalindromeCheck(){
        String word = "madam";
        LinkedList<Character> list = new LinkedList<>();

        for(int i = 0; i < word.length(); i++){
            list.add(word.charAt(i));
        }

        boolean isPalindrome = true;

        while(list.size() > 1){
            if(!list.removeFirst().equals(list.removeLast())){
                isPalindrome = false;
                break;
            }
        }

        System.out.println("UC8 Result:");

        if(isPalindrome){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        System.out.println();
    }

    // UC9: Recursive Palindrome Checker
    static void uc9RecursivePalindromeCheck(){
        String word = "madam";

        System.out.println("UC9 Result:");

        if(isPalindromeRecursive(word, 0, word.length() - 1)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }

        System.out.println();
    }

    static boolean isPalindromeRecursive(String word, int start, int end){
        if(start >= end){
            return true;
        }

        if(word.charAt(start) != word.charAt(end)){
            return false;
        }

        return isPalindromeRecursive(word, start + 1, end - 1);
    }

    // UC10: Case-Insensitive & Space-Ignored Palindrome Checker
    static void uc10CaseInsensitiveSpaceIgnoredPalindrome(){
        String word = "Never Odd Or Even";

        String processed = word.replaceAll("\\s+", "").toLowerCase();
        String reversed = new StringBuilder(processed).reverse().toString();

        System.out.println("UC10 Result:");

        if(processed.equals(reversed)){
            System.out.println("\"" + word + "\" is a Palindrome (ignoring case and spaces)");
        } else {
            System.out.println("\"" + word + "\" is NOT a Palindrome");
        }

        System.out.println();
    }

    // UC11: Object-Oriented Palindrome Service
    static void uc11ObjectOrientedPalindromeService(){
        String word = "madam";

        PalindromeChecker checker = new PalindromeChecker();

        System.out.println("UC11 Result:");

        if(checker.checkPalindrome(word)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}

// Separate service class demonstrating encapsulation
class PalindromeChecker {

    public boolean checkPalindrome(String word){
        Stack<Character> stack = new Stack<>();

        for(int i = 0; i < word.length(); i++){
            stack.push(word.charAt(i));
        }

        String reversed = "";

        while(!stack.isEmpty()){
            reversed += stack.pop();
        }

        return word.equals(reversed);
    }
}