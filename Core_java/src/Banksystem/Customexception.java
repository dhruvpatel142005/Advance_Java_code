package Banksystem;

public class Customexception extends Exception{

	private double amount;

	public Customexception(double amount) {
		this.amount = amount;
	}
	
	public double getAmount()
	{
		return amount;
	}
	
}
