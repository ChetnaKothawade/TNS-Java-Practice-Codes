package tns;

import java.util.Scanner;

public class MethodOverlodingDriver {
	
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		MethodOverloading fund = new MethodOverloading();
		
		System.out.println("============== Welcome in Fund Transfer System ==============");
		
		for(; ;)
		{
			System.out.println("1. GPay");
	        System.out.println("2. Cheque");
	        System.out.println("3. Net Banking");
	        System.out.println("4. ATM");
	        System.out.println("5. Demand Draft (DD)");
	        System.out.println("6. Exit");
	        
	        System.out.println("Enter your choice: ");
	        int choice = sc.nextInt();
	        
	        switch(choice)
	        {
	        	case 1:
	        		System.out.print("Enter Phone Number: ");
	                long phno = sc.nextLong();
	                System.out.print("Enter Amount: ");
	                double amt = sc.nextDouble();
	                System.out.print("Enter PIN: ");
	                int pin = sc.nextInt();
	                fund.fundTransfer(phno, amt, pin);
	                System.out.println("----------------------------------------");
	                break;
	                
	        	case 2:
	        		sc.nextLine();
	        		System.out.println("Enter Name: ");
	        		String name = sc.nextLine();
	        		System.out.println("Enter Amount: ");
	        		double amt1 = sc.nextDouble();
	        		fund.fundTransfer(name, amt1);
	        		System.out.println("----------------------------------------");
	        		break;
	        		
	        	case 3:
	        		System.out.print("Enter Account Number: ");
	                long act = sc.nextLong();
	                System.out.print("Enter Amount: ");
	                double amt2 = sc.nextDouble();
	                System.out.print("Enter PIN: ");
	                int pin1 = sc.nextInt();
	                fund.fundTransfer(act, pin1, amt2);
	                System.out.println("----------------------------------------");
	                break;
	                
	        	case 4:
	        		System.out.print("Enter Amount: ");
	                double amt3= sc.nextDouble();
	                System.out.print("Enter PIN: ");
	                int pin2 = sc.nextInt();
	                fund.fundTransfer(amt3, pin2);
	                System.out.println("----------------------------------------");
	                break;
	                
	        	case 5:
	        		sc.nextLine();
	        		System.out.println("Enter Name: ");
	        		String name1 = sc.nextLine();
	        		System.out.println("Enter Amount: ");
	        		double amt4 = sc.nextDouble();
	        		System.out.println("Enter Account Number: ");
	        		long act1 = sc.nextLong();
	        		fund.fundTransfer(name1, amt4, act1);
	        		System.out.println("----------------------------------------");
	        		break;
	        		
	        	case 6:
	        		System.out.println("Do you want to exit? ");
	        		String response = sc.next();
	        		
	        		if(response.equalsIgnoreCase("yes"))
	        		{
	        			System.out.println("Thank you for using my transaction");
	        			sc.close();
	        			System.exit(0);
	        		}
	        		System.out.println("----------------------------------------");
	        		break;
	        		
	        	default:
	        		System.out.println("Not Exist");
	                
	        }
		}
	}

}
