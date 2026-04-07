package tns;

public class NestedIfElse {
	
	public static void main(String[] args) {
		
		int marks = 75;

        if (marks >= 40) {
            if (marks >= 75) {
                System.out.println("Distinction");
            } else {
                System.out.println("Pass");
            }
        } else {
            System.out.println("Fail");
        }
	}

}
