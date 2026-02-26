package com.collection;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.ListIterator;

public class Arraylist {
	public static void main(String[] args) {
		ArrayList al = new ArrayList();
		al.add(10);
		al.add("Dhruv");
		al.add('d');
		al.add(true);
		al.add(10);
		al.add(null);
		al.add(50.45);
		al.set(4, 191);
		
		System.out.println(al);
		System.out.println(al.isEmpty());
		System.out.println(al.indexOf(10));
		System.out.println(al.lastIndexOf(al));
		
		System.out.println("------Iterator Elements --------");
		
		Iterator itr = al.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
		System.out.println("------ List Iterator Elements --------");
		
		
		ListIterator litr=al.listIterator();
		while(litr.hasNext())
		{
			litr.set(litr.next()+" Dhruv ");
		}
		
		
		litr = al.listIterator();
		while(litr.hasNext())
		{
			System.out.println(litr.next());
		}
		
		System.out.println("------Reverse List Iterator Elements --------");
		while(litr.hasPrevious())
		{
			System.out.println(litr.previous());
		}
	}
}
