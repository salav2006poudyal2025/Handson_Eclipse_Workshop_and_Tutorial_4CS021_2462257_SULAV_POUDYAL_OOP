package aajakotutorial;

import java.io.FileWriter;
import java.io.Writer;
import java.io.IOException;

public class TaskWriter {
    public static void main(String[] args) {
        String data = "Java is a high level programming language";
        try {
            Writer writer = new FileWriter("task3.txt");
            
            writer.write(data);
            
            writer.close();
            
            System.out.println("Data written successfully to task3.txt");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}