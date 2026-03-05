package com.palindromechecker;

public class UseCaseNinePalindromerChecker {


	public static void main(String[] args) {
		String input = "level";
		boolean result = isPalindromeRecursive(input, 0, input.length() - 1);


		System.out.println("Input : " + input);
		System.out.println("Is Palindrome? : " + result);
	}


	private static boolean isPalindromeRecursive(String s, int start, int end) {
		if (start >= end) return true;
		if (s.charAt(start) != s.charAt(end)) return false;
		return isPalindromeRecursive(s, start + 1, end - 1);
	}
}

