package com.palindromechecker;

import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Stack;

public class UseCaseSixPalindromerChecker {

    public static void main(String[] args) {

        String input = "civic";

        Queue<Character> queue = new ArrayDeque<>();
        Stack<Character> stack = new Stack<>();

        for (char c : input.toCharArray()) {
            queue.offer(c);   
            stack.push(c);    
        }

        boolean isPalindrome = true;

        while (!queue.isEmpty()) {
            if (!queue.poll().equals(stack.pop())) {
                isPalindrome = false;
                break;
            }
        }

        System.out.println("Input : " + input);
        System.out.println("Is Palindrome : " + isPalindrome);
    }
}