package tns;

public class Identifier 
{

    public static void main(String[] args) 
    {

        // Valid Identifiers
        int age = 21;
        String studentName = "Chetna";
        double totalMarks = 450.75;
        char grade = 'A';
        boolean isPassed = true;

        System.out.println("Age: " + age);
        System.out.println("Student Name: " + studentName);
        System.out.println("Total Marks: " + totalMarks);
        System.out.println("Grade: " + grade);
        System.out.println("Passed: " + isPassed);

        // Invalid Identifiers 
        // int 1num = 10;        // Cannot start with number
        // int my name = 20;     // Space not allowed
        // int class = 5;        // 'class' is a keyword
        
        //varible declaration 
        //int static=13;  // error bcoz keyword cannot be identifier 
      		
      	//int num1=13;  error bcoz do  ot add space 
      		
      	//int num=13; error boca speacial symbols not allowed 
      		
      	int $num1 = 20;
      	System.out.println("Value of the number is :"+ $num1);
      		
      	String studentName1="Aditya";
      	System.out.println("Student name is :"+ studentName1);
      		
      	char Gender='M';
      	System.out.println("Gender :"+Gender);
    }
}