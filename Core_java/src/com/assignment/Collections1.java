package com.assignment;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;

public class Collections1 {
    public static void main(String[] args) {

      
        ArrayList al = new ArrayList<>();
        al.add("Apple");
        al.add("Banana");
        al.add("Mango");
        al.add("Kiwi");
        al.add("Graps");

        System.out.println("ArrayList Elements:");
		Iterator itr = al.iterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}

        
        LinkedList linkedList = new LinkedList<>();
        linkedList.add("Red");
        linkedList.add("Green");
        linkedList.add("Blue");
        linkedList.add("Violate");
        linkedList.add("Purple");
        linkedList.add("Brown");

        System.out.println("LinkedList Elements:");
        Iterator itr1 = linkedList.iterator();
		while(itr1.hasNext())
		{
			System.out.println(itr1.next());
		}
    }
}