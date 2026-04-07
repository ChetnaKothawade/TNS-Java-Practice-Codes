package tns;

public class Switch {
	
	public static void main(String[] args) {

        int choice = 2;

        switch (choice) {

            case 1:
                System.out.println("You selected Option 1");
                break;

            case 2:
                System.out.println("You selected Option 2");
                break;

            case 3:
                System.out.println("You selected Option 3");
                break;

            default:
                System.out.println("Invalid choice");
        }
    }
}
