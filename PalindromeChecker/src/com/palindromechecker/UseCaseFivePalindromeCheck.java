/**
 * @author Developer
 * @version 5.0
 */
package com.palindromechecker;

import java.util.Stack;

public class UseCaseFivePalindromeCheck {

    public static void main(String[] args) {
        String input = "noon";

        if (input == null) {
            System.out.println("Input : null");
            System.out.println("Is Palindrome : false");
            return;
        }

        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            stack.push(c);
        }

        boolean isPalindrome = true;

        for (char c : input.toCharArray()) {
            if (c != stack.pop()) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome : " + isPalindrome);
    }
}