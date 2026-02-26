package com.mypackage;

public class AccessModi0fiers {

	private int privateVar = 10;
    int defaultVar = 20;           // default
    protected int protectedVar = 30;
    public int publicVar = 40;

    public void display() {
        System.out.println("Private: " + privateVar);
        System.out.println("Default: " + defaultVar);
        System.out.println("Protected: " + protectedVar);
        System.out.println("Public: " + publicVar);
    }
	
}
