package tns;

import java.util.Scanner;

public class VotingSystem {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter your age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("You are eligible to vote");

            System.out.println("Choose your candidate:");
            System.out.println("1. Candidate A");
            System.out.println("2. Candidate B");
            System.out.println("3. Candidate C");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("You voted for Candidate A");
                    break;
                case 2:
                    System.out.println("You voted for Candidate B");
                    break;
                case 3:
                    System.out.println("You voted for Candidate C");
                    break;
                default:
                    System.out.println("Invalid choice");
            }

        } else {
            System.out.println("You are not eligible to vote");
        }

        sc.close();
    }
}