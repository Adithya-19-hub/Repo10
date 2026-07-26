import java.util.Scanner;

public class file1 {
    public static void main(String args[]) {
        Scanner obj = new Scanner(System.in); // Scanner object.

        System.out.println("Enter your name");
        String name = obj.nextLine();
        System.out.println("My name is: " + name);
        
        System.out.println("Enter your first name: ");
        String firstName = obj.next();
        System.out.println("FirstName is: " + firstName
        );
        obj.close(); // Scanner class is closed.

        // Uncommited changes
        System.out.println("Strings in java");
        String str1 = "Hello";
        System.out.println(str1); // Hello
    }
}
