public class PalindromeCheckerApp {

    public static void main(String[] args){
        System.out.println("Welcome to Palindrome checker");
        checkPalindrome();   // calling the method
    }

    static void checkPalindrome(){
        String word = "madam";   // hardcoded string
        String reversed = "";

        for(int i = word.length() - 1; i >= 0; i--){
            reversed = reversed + word.charAt(i);
        }

        if(word.equals(reversed)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }

    public class PalindromeCheckerApp {

    public static void main(String[] args){
        System.out.println("Welcome to Palindrome checker");
        checkPalindromeReverse();
    }

    static void checkPalindromeReverse(){
        String word = "madam";   // hardcoded string
        String reversed = new StringBuilder(word).reverse().toString();

        if(word.equals(reversed)){
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}
}