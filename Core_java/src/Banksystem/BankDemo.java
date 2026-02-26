package Banksystem;

import java.util.Scanner;

public class BankDemo {

	public static void main(String[] args) {
		double amount;
		Scanner sc=new Scanner(System.in);
		Checkingaccount c=new Checkingaccount(1,100000,"Banko Patel");
		while(true)
		{
			System.out.println("***************************************************");
			System.out.println("1. Deposit Amount.");
			System.out.println("2. Withdraw Amount.");
			System.out.println("3. Check Bank Balance");
			System.out.println("4. Exit");
			System.out.println("***************************************************");
			System.out.print("Enter Your Choice: ");
			int choice = sc.nextInt();
			System.out.println("***************************************************");
			if(choice==1)
			{
				System.out.print("Enter the Amount for Deposit : ");
				amount=sc.nextDouble();
				c.deposit(amount);
			}
			else if(choice==2)
			{
				System.out.print("Enter the Amount for Withdraw : ");
				amount=sc.nextDouble();
				try
				{
					c.withdraw(amount);
				}
				catch (Customexception e)
				{
					System.out.println("You have " +c.getbalance()+ " Rs. so cannot Withdraw this Amount." );
					
				}

			}
			else if(choice==3)
			{
				c.checkbalance();
			}
			else if(choice==4)
			{
				System.out.println("Thank You.");
				break;
			}
			else
			{
				System.out.println("Invalid Choice");
			}
			System.out.println("***************************************************");
		}
	}
}
