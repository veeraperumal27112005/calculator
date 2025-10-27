import java.time.Year;
import java.util.Scanner;

public class AgeCalculator {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Get the birth year from user
        System.out.print("Enter your birth year: ");
        int birthYear = scanner.nextInt();
        
        // Get current year
        int currentYear = Year.now().getValue();
        
        // Calculate age
        int age = currentYear - birthYear;
        
        // Display the result
        System.out.println("Your age is: " + age + " years");
        
        scanner.close();
    }
}