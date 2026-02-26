package com.assignment;

interface Payment
{
	void pay();
	void refund();
	void checkstatus();
}

class Creditcard implements Payment
{
	public void pay()
	{
		System.out.println("Payment Done by Creditcard.");
	}
	public void refund()
	{
		System.out.println("Payment Refunded by Creditcard. ");
	}
	public void checkstatus()
	{
		System.out.println("Payment Status Will checked of Creditcard.");
	}
}
class UPI implements Payment
{
	public void pay()
	{
		System.out.println("Payment Done by UPI.");
	}
	public void refund()
	{
		System.out.println("Payment Refunded by UPI. ");
	}
	public void checkstatus()
	{
		System.out.println("Payment Status Will checked of UPI.");
	}
}
public class PaymentGateway {

	public static void main(String[] args) {
		Creditcard cc=new Creditcard();
		cc.pay();
		cc.refund();
		cc.checkstatus();
		
		UPI upi=new UPI();
		upi.pay();
		upi.refund();
		upi.checkstatus();
	}
}
