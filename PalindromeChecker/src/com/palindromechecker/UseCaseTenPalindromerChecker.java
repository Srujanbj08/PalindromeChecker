package com.palindromechecker;

public class UseCaseTenPalindromerChecker {
	
	    public static void main(String[] args) {
	        String input = "madam";
	        boolean result = isPalindromeNormalized(input);

	        System.out.println("Input : " + input);
	        System.out.println("Is Palindrome? : " + result);
	    }

	    public static boolean isPalindromeNormalized(String input) {
	        String normalized = input.replaceAll("[^A-Za-z0-9]", "").toLowerCase();

	        int i = 0, j = normalized.length() - 1;
	        while (i < j) {
	            if (normalized.charAt(i) != normalized.charAt(j)) return false;
	            i++; j--;
	        }
	        return true;
	    }
	}

