import java.util.Scanner;

public class StudentApp {
    public static void main(String[] args) {
        // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        
        // Prompt user for student information
        System.out.print("Enter Student ID: ");
        String studentID = scanner.nextLine();
        
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        
        System.out.print("Enter Course: ");
        String course = scanner.nextLine();
        
        // Instantiate StudentRecord object with user-provided data
        StudentRecord student = new StudentRecord(studentID, name, course);
        
        // Call displayInfo method to display student details
        student.displayInfo();
        
        // Close the scanner
        scanner.close();
    }
}
