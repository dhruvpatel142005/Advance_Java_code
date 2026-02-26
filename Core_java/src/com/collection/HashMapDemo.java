package com.collection;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Set;

public class HashMapDemo {
	public static void main(String[] args) {
		HashMap hm=new HashMap();
		hm.put(101, "Dhruv1");
		hm.put(102, "Dhruv2");
		hm.put(103, "Dhruv3");
		hm.put(104, "Dhruv4");
		
		System.out.println(hm);
		System.out.println(hm.get(102));
		Set set =hm.entrySet();
		
		Iterator itr = set.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
		
	}
}
