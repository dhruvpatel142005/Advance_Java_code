package Banksystem;

import java.util.Scanner;

public class Checkingaccount {

	private int acno;
	public double balance;
	private String cname;
	
	Scanner sc=new Scanner(System.in);

	public Checkingaccount(int acno, double balance, String cname) {
		
		this.acno = acno;
		this.balance = balance;
		this.cname = cname;
		System.out.println("Hello "+cname+" ,your account "+acno+" is open with "+balance+" Rs.");
		
	}
	public void deposit(double amount)
	{
		this.balance=this.balance+amount;
	}
	public void withdraw(double amount)  throws Customexception
	{
		if(amount<=balance)
		{
			this.balance=this.balance-amount;
		}
		else
		{
			throw new Customexception(amount-this.balance);
			
		}
	}
	public double getbalance()
	{
		return this.balance;
	}
	
	public void checkbalance()
	{
		System.out.println("Your Bank Balance is : " + this.balance);
	}
	
}
