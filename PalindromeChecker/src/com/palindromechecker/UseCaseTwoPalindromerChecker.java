package com.palindromechecker;

public class UseCaseTwoPalindromerChecker {

    public static void main(String[] args) {

        String input = "madam";

        boolean isPalindrome = isPalindrome(input);

        System.out.println("Input text: " + input);
        System.out.println("Is it a Palindrome? : " + isPalindrome);
    }

    private static boolean isPalindrome(String input) {
        if (input == null) return false;

        for (int i = 0; i < input.length() / 2; i++) {
            char left = input.charAt(i);
            char right = input.charAt(input.length() - 1 - i);
            if (left != right) {
                return false;
            }
        }
        return true;
    }
}