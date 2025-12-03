package org.example;

public class Main {
    public static String palindrome(String a) {
        int p = 0;
        for(int i=0; i<a.length(); i++){
            if (a.charAt(i)==a.charAt(a.length()-i-1)){
                p = p + 1;
            } else {
                p = p + 0;
            }
        }
        if(p==a.length()){
            return a + " is a palindrome";
        } else {
            return a + " isn't a palindrome";
        }
    }
    public static void main() {
        System.out.println(palindrome("level"));
        System.out.println(palindrome("java"));
        System.out.println(palindrome("javaj"));
        System.out.println(palindrome("Geeks"));
        System.out.println(palindrome("racecar"));
        System.out.println(palindrome("A_jsdfhkajsdhfkjashdfjhasdkfhaksjdhfvn_A"));
        System.out.println(palindrome("g"));
    }
}
