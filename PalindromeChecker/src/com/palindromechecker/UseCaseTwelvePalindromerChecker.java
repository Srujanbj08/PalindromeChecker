package com.palindromechecker;

	
	import java.util.ArrayDeque;
	import java.util.Deque;
	import java.util.Stack;

	public class UseCaseTwelvePalindromerChecker {

	    public static void main(String[] args) {
	        String input = "level";

	        PalindromeStrategy strategy = new StackStrategy();  

	        PalindromeContext context = new PalindromeContext(strategy);
	        boolean result = context.execute(input);

	        System.out.println("Strategy : " + strategy.getClass().getSimpleName());
	        System.out.println("Input    : " + input);
	        System.out.println("Is Palindrome? : " + result);

	        context.setStrategy(new DequeStrategy());
	        boolean result2 = context.execute(input);
	        System.out.println("\nSwitched Strategy : DequeStrategy");
	        System.out.println("Is Palindrome? : " + result2);
	    }
	}

	interface PalindromeStrategy {
	    boolean check(String input);
	}

	class StackStrategy implements PalindromeStrategy {
	    @Override
	    public boolean check(String input) {
	        if (input == null) return false;
	        Stack<Character> stack = new Stack<>();
	        for (char c : input.toCharArray()) stack.push(c);
	        for (char c : input.toCharArray()) {
	            if (c != stack.pop()) return false;
	        }
	        return true;
	    }
	}

	class DequeStrategy implements PalindromeStrategy {
	    @Override
	    public boolean check(String input) {
	        if (input == null) return false;
	        Deque<Character> dq = new ArrayDeque<>();
	        for (char c : input.toCharArray()) dq.addLast(c);
	        while (dq.size() > 1) {
	            if (!dq.removeFirst().equals(dq.removeLast())) return false;
	        }
	        return true;
	    }
	}

	class PalindromeContext {
	    private PalindromeStrategy strategy;

	    public PalindromeContext(PalindromeStrategy strategy) {
	        this.strategy = strategy;
	    }

	    public void setStrategy(PalindromeStrategy strategy) {
	        this.strategy = strategy;
	    }

	    public boolean execute(String input) {
	        return strategy.check(input);
	    }
	}

