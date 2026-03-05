package com.palindromechecker;

public class UseCaseThirteenPalindromerChecker {

	    public static void main(String[] args) {

	        String input = "level";

	        System.out.println("Input: " + input);

	      
	        long start1 = System.nanoTime();
	        boolean result1 = isPalindromeReverse(input);
	        long end1 = System.nanoTime();
	        long time1 = end1 - start1;

	        System.out.println("\nMethod 1: Reverse String Palindrome");
	        System.out.println("Is Palindrome? : " + result1);
	        System.out.println("Execution Time : " + time1 + " ns");


	     
	        long start2 = System.nanoTime();
	        boolean result2 = isPalindromeTwoPointer(input);
	        long end2 = System.nanoTime();
	        long time2 = end2 - start2;

	        System.out.println("\nMethod 2: Two Pointer Palindrome");
	        System.out.println("Is Palindrome? : " + result2);
	        System.out.println("Execution Time : " + time2 + " ns");


	        System.out.println("\n--- PERFORMANCE SUMMARY ---");
	        System.out.println("Reverse Method Time     : " + time1 + " ns");
	        System.out.println("Two Pointer Method Time : " + time2 + " ns");
	    }


	    private static boolean isPalindromeReverse(String input) {
	        String normalized = input.replaceAll(" ", "").toLowerCase();
	        String reversed = new StringBuilder(normalized).reverse().toString();
	        return normalized.equals(reversed);
	    }

	    private static boolean isPalindromeTwoPointer(String input) {
	        String s = input.replaceAll(" ", "").toLowerCase();
	        int start = 0;
	        int end = s.length() - 1;

	        while (start < end) {
	            if (s.charAt(start) != s.charAt(end)) {
	                return false;
	            }
	            start++;
	            end--;
	        }
	        return true;
	    }
	}

