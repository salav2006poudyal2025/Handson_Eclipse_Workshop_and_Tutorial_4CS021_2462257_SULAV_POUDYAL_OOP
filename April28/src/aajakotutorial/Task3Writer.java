package aajakotutorial;

import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.IOException;

public class Task3Writer {
    public static void main(String[] args) {
        String data = "Java is a high level programming language";
        try {
            OutputStream out = new FileOutputStream("task3.txt");
            
            byte[] dataBytes = data.getBytes();
            
            out.write(dataBytes);
            
            out.close();
            
            System.out.println("Data written successfully to task3.txt");
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
