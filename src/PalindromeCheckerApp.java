import java.util.*;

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
        uc12StrategyPatternPalindrome();
        uc13PerformanceComparison();
    }

    // UC1
    static void uc1WelcomeMessage(){
        System.out.println("Welcome to Palindrome Checker\n");
    }

    // UC2
    static void uc2HardcodedPalindromeResult(){
        String word = "madam";
        System.out.println("UC2 Result:");
        System.out.println(word + " is a Palindrome\n");
    }

    // UC3
    static void uc3StringReversePalindromeCheck(){
        String word = "madam";
        String reversed = new StringBuilder(word).reverse().toString();

        System.out.println("UC3 Result:");
        System.out.println(word.equals(reversed) ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC4
    static void uc4CharArrayPalindromeCheck(){
        String word = "madam";
        char[] chars = word.toCharArray();

        int start = 0, end = chars.length-1;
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
        System.out.println(isPalindrome ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC5
    static void uc5StackPalindromeCheck(){
        String word = "madam";
        Stack<Character> stack = new Stack<>();

        for(char c: word.toCharArray())
            stack.push(c);

        String reversed="";
        while(!stack.isEmpty())
            reversed += stack.pop();

        System.out.println("UC5 Result:");
        System.out.println(word.equals(reversed) ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC6
    static void uc6QueueStackPalindromeCheck(){
        String word="madam";

        Stack<Character> stack=new Stack<>();
        Queue<Character> queue=new LinkedList<>();

        for(char c:word.toCharArray()){
            stack.push(c);
            queue.add(c);
        }

        boolean isPalindrome=true;

        while(!stack.isEmpty()){
            if(stack.pop()!=queue.remove()){
                isPalindrome=false;
                break;
            }
        }

        System.out.println("UC6 Result:");
        System.out.println(isPalindrome ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC7
    static void uc7DequePalindromeCheck(){
        String word="madam";

        Deque<Character> deque=new ArrayDeque<>();

        for(char c:word.toCharArray())
            deque.addLast(c);

        boolean isPalindrome=true;

        while(deque.size()>1){
            if(deque.removeFirst()!=deque.removeLast()){
                isPalindrome=false;
                break;
            }
        }

        System.out.println("UC7 Result:");
        System.out.println(isPalindrome ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC8
    static void uc8LinkedListPalindromeCheck(){
        String word="madam";

        LinkedList<Character> list=new LinkedList<>();

        for(char c:word.toCharArray())
            list.add(c);

        boolean isPalindrome=true;

        while(list.size()>1){
            if(!list.removeFirst().equals(list.removeLast())){
                isPalindrome=false;
                break;
            }
        }

        System.out.println("UC8 Result:");
        System.out.println(isPalindrome ? word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC9
    static void uc9RecursivePalindromeCheck(){
        String word="madam";

        System.out.println("UC9 Result:");
        System.out.println(isPalindromeRecursive(word,0,word.length()-1) ?
                word+" is a Palindrome" : word+" is NOT a Palindrome");
        System.out.println();
    }

    static boolean isPalindromeRecursive(String word,int start,int end){
        if(start>=end) return true;
        if(word.charAt(start)!=word.charAt(end)) return false;
        return isPalindromeRecursive(word,start+1,end-1);
    }

    // UC10
    static void uc10CaseInsensitiveSpaceIgnoredPalindrome(){
        String word="Never Odd Or Even";

        String processed=word.replaceAll("\\s+","").toLowerCase();
        String reversed=new StringBuilder(processed).reverse().toString();

        System.out.println("UC10 Result:");
        System.out.println(processed.equals(reversed) ?
                "\""+word+"\" is a Palindrome" :
                "\""+word+"\" is NOT a Palindrome");
        System.out.println();
    }

    // UC11
    static void uc11ObjectOrientedPalindromeService(){
        String word="madam";

        PalindromeChecker checker=new PalindromeChecker();

        System.out.println("UC11 Result:");
        System.out.println(checker.checkPalindrome(word) ?
                word+" is a Palindrome" :
                word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC12
    static void uc12StrategyPatternPalindrome(){

        String word="madam";

        PalindromeStrategy strategy=new StackStrategy();
        PalindromeContext context=new PalindromeContext(strategy);

        System.out.println("UC12 Result:");
        System.out.println(context.check(word) ?
                word+" is a Palindrome" :
                word+" is NOT a Palindrome");
        System.out.println();
    }

    // UC13 Performance Comparison
    static void uc13PerformanceComparison(){

        String word="madam";

        System.out.println("UC13 Performance Comparison:");

        long start,end;

        start=System.nanoTime();
        new StringBuilder(word).reverse().toString();
        end=System.nanoTime();
        System.out.println("StringBuilder Reverse Time: "+(end-start)+" ns");

        start=System.nanoTime();
        uc5StackPalindromeCheckInternal(word);
        end=System.nanoTime();
        System.out.println("Stack Method Time: "+(end-start)+" ns");

        start=System.nanoTime();
        uc7DequePalindromeCheckInternal(word);
        end=System.nanoTime();
        System.out.println("Deque Method Time: "+(end-start)+" ns");

        System.out.println();
    }

    // helper methods for performance test
    static boolean uc5StackPalindromeCheckInternal(String word){

        Stack<Character> stack=new Stack<>();

        for(char c:word.toCharArray())
            stack.push(c);

        String reversed="";
        while(!stack.isEmpty())
            reversed+=stack.pop();

        return word.equals(reversed);
    }

    static boolean uc7DequePalindromeCheckInternal(String word){

        Deque<Character> deque=new ArrayDeque<>();

        for(char c:word.toCharArray())
            deque.addLast(c);

        while(deque.size()>1){
            if(deque.removeFirst()!=deque.removeLast())
                return false;
        }

        return true;
    }
}


// UC11 helper class
class PalindromeChecker{

    public boolean checkPalindrome(String word){

        Stack<Character> stack=new Stack<>();

        for(char c:word.toCharArray())
            stack.push(c);

        String reversed="";
        while(!stack.isEmpty())
            reversed+=stack.pop();

        return word.equals(reversed);
    }
}


// Strategy Pattern
interface PalindromeStrategy{
    boolean isPalindrome(String word);
}

class StackStrategy implements PalindromeStrategy{

    public boolean isPalindrome(String word){

        Stack<Character> stack=new Stack<>();

        for(char c:word.toCharArray())
            stack.push(c);

        String reversed="";
        while(!stack.isEmpty())
            reversed+=stack.pop();

        return word.equals(reversed);
    }
}

class DequeStrategy implements PalindromeStrategy{

    public boolean isPalindrome(String word){

        Deque<Character> deque=new ArrayDeque<>();

        for(char c:word.toCharArray())
            deque.addLast(c);

        while(deque.size()>1){
            if(deque.removeFirst()!=deque.removeLast())
                return false;
        }

        return true;
    }
}

class PalindromeContext{

    private PalindromeStrategy strategy;

    public PalindromeContext(PalindromeStrategy strategy){
        this.strategy=strategy;
    }

    public boolean check(String word){
        return strategy.isPalindrome(word);
    }
}