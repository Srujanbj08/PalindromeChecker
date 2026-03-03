/**
 * @author Developer
 * @version 3.0
 */
package com.palindromechecker;

public class UseCaseThreePalindromerChecker {

	public static void main(String[] args) { 

		String input = "level";
		String reversed = "";

		for (int i = input.length() - 1; i >= 0; i--) {
			reversed = reversed + input.charAt(i);
		}

		boolean isPalindrome = input.equals(reversed);

		System.out.println("Input word : " + input);
		System.out.println("Reversed word : " + reversed);
		System.out.println("Is Palindrome : " + isPalindrome);
	}
}




