package com.collection;

import java.util.Stack;

public class StackDemo {
	public static void main(String[] args) {
		Stack s=new Stack();
		
		s.push(10);
		s.push("Dhruv");
		s.push('d');
		s.push(true);
		s.push(10);
		s.push(null);
		s.push(50.45);
		System.out.println(s);
		
		s.pop();
		System.out.println(s);
		s.remove(3);
		System.out.println(s);
		s.pop();
		System.out.println(s);
		s.pop();
		System.out.println(s);
		
	}
}
