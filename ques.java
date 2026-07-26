import java.util.Scanner;
// import java.io.*;

class Main {
    public static void main(String args[]) {
        Scanner obj = new Scanner(System.in);
        System.out.println("Enter the sentence:");
        String a = obj.nextLine();
        System.out.println(a);
        int ans = a.length(); // returns the length of the string.
        System.out.println("Length of string is:" + ans);

        char res = a.charAt(1);
        System.out.println(res);

        int index = a.indexOf('A');
        System.out.println(index);

        String h = a.substring(1,5);
        System.out.println(h);

        // Traversing the string from left to right.
        System.out.println("Enter traverse string:");
        String ltraverse = obj.nextLine();
        System.out.println(ltraverse);
        obj.close();


        StringBuilder result = new StringBuilder(); // It is a mutable and it provides built in method called reverse().
        result.append(ltraverse);

        result.reverse();
        System.out.println(result);
    }
}