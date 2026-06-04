//You have the text file with the given number range from 1 to 10. Each number is separated by space in between. Write the program to read the number from the text file then write the odd number into odd.txt file and even number into even.txt file. The program should have the following methods.
package aaajakoworkshop9;
import java.io.*;
import java.util.*;

public class NumberSeparator {

    public List<Integer> read(String filePath) {
        List<Integer> numbers = new ArrayList<>();
        try (Scanner scanner = new Scanner(new File(filePath))) {
            while (scanner.hasNextInt()) {
                numbers.add(scanner.nextInt());
            }
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
        }
        return numbers;
    }

    public List<Integer> getEven(List<Integer> numbers) {
        List<Integer> evenNumbers = new ArrayList<>();
        for (int num : numbers) {
            if (num % 2 == 0) {
                evenNumbers.add(num);
            }
        }
        return evenNumbers;
    }

    public List<Integer> getOdd(List<Integer> numbers) {
        List<Integer> oddNumbers = new ArrayList<>();
        for (int num : numbers) {
            if (num % 2 != 0) {
                oddNumbers.add(num);
            }
        }
        return oddNumbers;
    }

    public void write(List<Integer> numbers, String filePath) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filePath))) {
            for (int num : numbers) {
                writer.print(num + " ");
            }
        } catch (IOException e) {
            System.err.println("Error writing file: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        NumberSeparator separator = new NumberSeparator();

        String inputPath = "numbers.txt"; 
        String oddPath = "odd.txt";
        String evenPath = "even.txt";

        List<Integer> numbers = separator.read(inputPath);
        List<Integer> oddNumbers = separator.getOdd(numbers);
        List<Integer> evenNumbers = separator.getEven(numbers);

        separator.write(oddNumbers, oddPath);
        separator.write(evenNumbers, evenPath);

        System.out.println("Odd and even numbers have been written to respective files.");
    }
}
