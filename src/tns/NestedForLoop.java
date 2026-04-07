package tns;

public class NestedForLoop {
	
	public static void main(String[] args) {
		
		 System.out.println("Nested For Loop:");
	        for (int i = 1; i <= 3; i++) {
	            for (int m = 1; m <= 3; m++) {
	                System.out.print("* ");
	            }
	            System.out.println();
	        }
	        
	    System.out.println("========================");
	    
	    System.out.println("Pattern:");
        for (int r = 1; r <= 4; r++) {
            for (int c = 1; c <= r; c++) {
                System.out.print(c + " ");
            }
            System.out.println();
        }
	}
}
