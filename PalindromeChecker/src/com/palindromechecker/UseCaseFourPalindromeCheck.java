/**
 * @author Developer
 * @version 4.0
 */
package com.palindromechecker;

public class UseCaseFourPalindromeCheck {

	    public static void main(String[] args) {

	        String input = "level";
	        char[] arr = input.toCharArray();

	        int start = 0;
	        int end = arr.length - 1;

	        boolean isPalindrome = true;

	        while (start < end) {
	            if (arr[start] != arr[end]) {
	                isPalindrome = false;
	                break;
	            }
	            start++;
	            end--;
	        }

	        System.out.println("Input : " + input);
	        System.out.println("Is Palindrome : " + isPalindrome);
	    }
	}
	


