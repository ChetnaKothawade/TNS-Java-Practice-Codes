package tns;

public class MenuSelection {

    public static void main(String[] args) {
    	
    	// example using break, continue, and switch
    	
        for (int i = 1; i <= 5; i++) {

            int choice = i;  

            switch (choice) {

                case 1:
                    System.out.println("Option 1 Selected");
                    break;

                case 2:
                    System.out.println("Option 2 Selected");
                    break;

                case 3:
                    System.out.println("Invalid Option, skipping...");
                    continue;   

                case 4:
                    System.out.println("Option 4 Selected");
                    break;

                case 5:
                    System.out.println("Exit Program");
                    break;  
            }

            if (choice == 5) {
                break;   
            }

            System.out.println("Processing next...\n");
        }
    }
}