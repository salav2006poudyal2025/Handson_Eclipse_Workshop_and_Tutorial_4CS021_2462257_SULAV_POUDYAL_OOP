package aajakotutorial;
import java.io.FileReader;
import java.io.Reader;
import java.io.IOException;

public class TaskReader {
    public static void main(String[] args) {
        try {
            Reader reader = new FileReader("task3.txt");
            int character;
            
            while ((character = reader.read()) != -1) {
                System.out.print((char) character);
            }
            
            reader.close();
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}

