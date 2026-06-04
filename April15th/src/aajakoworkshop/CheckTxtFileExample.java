//17.	Develop a Java program to check if a given string represents a file with a ".txt" extension.

package aajakoworkshop;
import java.util.Scanner;

public class CheckTxtFileExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the filename: ");
        String filename = scanner.nextLine();

        // Check if the filename ends with ".txt"
        if (filename.toLowerCase().endsWith(".txt")) {
            System.out.println("The file is a .txt file.");
        } else {
            System.out.println("The file is NOT a .txt file.");
        }

        scanner.close();
    }
}
