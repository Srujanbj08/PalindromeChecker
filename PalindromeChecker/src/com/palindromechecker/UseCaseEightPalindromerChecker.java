package com.palindromechecker;

public class UseCaseEightPalindromerChecker {
	    static class Node {
	        char data;
	        Node next;

	        Node(char data) {
	            this.data = data;
	        }
	    }

	    static boolean isPalindrome(Node head) {

	        if (head == null || head.next == null)
	            return true;

	        Node slow = head;
	        Node fast = head;

	        while (fast != null && fast.next != null) {
	            slow = slow.next;
	            fast = fast.next.next;
	        }

	        Node secondHalf = reverse(slow);
	        Node firstHalf = head;

	        while (secondHalf != null) {
	            if (firstHalf.data != secondHalf.data)
	                return false;

	            firstHalf = firstHalf.next;
	            secondHalf = secondHalf.next;
	        }

	        return true;
	    }

	    static Node reverse(Node head) {
	        Node prev = null;
	        Node current = head;

	        while (current != null) {
	            Node nextNode = current.next;
	            current.next = prev;
	            prev = current;
	            current = nextNode;
	        }

	        return prev;
	    }

	    public static void main(String[] args) {

	        String input = "madam";

	        Node head = null;
	        Node tail = null;

	        for (char c : input.toCharArray()) {
	            Node newNode = new Node(c);
	            if (head == null) {
	                head = newNode;
	                tail = newNode;
	            } else {
	                tail.next = newNode;
	                tail = newNode;
	            }
	        }

	        boolean result = isPalindrome(head);

	        System.out.println("Input        : " + input);
	        System.out.println("Is Palindrome? : " + result);
	    }
	}



