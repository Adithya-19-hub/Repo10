import java.util.Scanner;

public class file1 {
    public static void main(String args[]) {
        Scanner obj = new Scanner(System.in); // Scanner object.

        System.out.println("Enter your name");
        String name = obj.nextLine();
        System.out.println("My name is: " + name);

        System.out.println("Enter your first name: ");
        String firstName = obj.next();
        System.out.println("FirstName is: " + firstName);
        obj.close(); // Scanner class is closed.

        // Array's are objects in java.
        int[] arr = new int[3]; // 4 x 3 = 12bytes and also additional 12 bytes space will get allocate.
        arr[0] = 100;
        arr[1] = 200;
        arr[2] = 300;
        System.out.println(arr[2]); // 300

        // iterating 1-d array using forloop
        for (int a = 0; a < arr.length; a++) {
            System.out.println(arr[a]);
        }
    }
}
