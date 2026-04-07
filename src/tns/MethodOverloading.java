package tns;

public class MethodOverloading 
{
	private double amt;
	private int pin;
	private long accountNo;
	private long phno;
	private String name;
	
	public void fundTransfer(long phno, double amt, int pin)
	{
		System.out.println("Welcome in GPay");
		System.out.println("Receiver Phone No. "+phno);
		System.out.println("Transfer Amount "+amt);
		System.out.println("Access Pin "+pin);
	}
	public void fundTransfer(String name, double amt)
	{
		System.out.println("Use Cheque");
		System.out.println("Receiver Name "+name);
		System.out.println("Receiver Amount "+amt);
	}
	public void fundTransfer(long accountNo, int pin, double amt)
	{
		System.out.println("Welcome in Net Banking");
		System.out.println("Receiver Account No. "+accountNo);
		System.out.println("Access Pin "+pin);
		System.out.println("Receiver Amount "+amt);
	}
	public void fundTransfer(double amt, int pin)
	{
		System.out.println("Use ATM");
		System.out.println("Receiver Amount "+amt);
		System.out.println("Access Pin "+pin);
	}
	public void fundTransfer(String name, double amt, long accountNo)
	{
		System.out.println("Using DD");
		System.out.println("Receiver Name "+name);
		System.out.println("Receiver Amount "+amt);
		System.out.println("Receiver Account No. "+accountNo);
	}
}
