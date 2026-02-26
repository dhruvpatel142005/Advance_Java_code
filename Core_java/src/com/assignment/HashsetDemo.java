package com.assignment;
import java.util.HashSet;

public class HashsetDemo {
	public static void main(String[] args) {
		HashSet hs = new HashSet();
		hs.add(10);
		hs.add("Dhruv");
		hs.add("Dhruv");
		hs.add('d');
		hs.add(true);
		hs.add(10);
		hs.add(null);
		hs.add(50.45);
		
		System.out.println(hs);
	}
}
