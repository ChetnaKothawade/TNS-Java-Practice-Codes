package tns;

public class IncreDecreOperator {
	
	public static void main(String[] args) {
		
		int a = 10;
        int b = 10;

        System.out.println("Pre-Increment: " + (++a)); // first increase, then use

        System.out.println("Post-Increment: " + (b++)); // first use, then increase
        System.out.println("Value of b after Post-Increment: " + b);

        int x = 10;
        int y = 10;
        
        System.out.println("Pre-Decrement: " + (--x)); // first decrease, then use

        System.out.println("Post-Decrement: " + (y--)); // first use, then decrease
        System.out.println("Value of y after Post-Decrement: " + y);
	}

}
