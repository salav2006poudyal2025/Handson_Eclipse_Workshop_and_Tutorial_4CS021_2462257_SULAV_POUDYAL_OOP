package aajakotutorial;

import java.io.FileInputStream;
import java.io.InputStream;
import java.io.IOException;

public class TaskRead {
    public static void main(String[] args) {
        try {
            InputStream input = new FileInputStream("task3.txt");
            int data;
            
            while ((data = input.read()) != -1) {
                System.out.print((char) data);
            }
            
            input.close();
        } catch (IOException e) {
            System.out.println("An error occurred: " + e.getMessage());
        }
    }
}
