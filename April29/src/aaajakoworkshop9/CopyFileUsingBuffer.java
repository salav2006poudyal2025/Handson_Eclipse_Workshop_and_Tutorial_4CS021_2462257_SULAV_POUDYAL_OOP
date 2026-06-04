//Write the program to read the content of one.txt file and write the content to the two.text file using BufferInputStream and BufferOutputStream.
package aaajakoworkshop9;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class CopyFileUsingBuffer {
    public static void main(String[] args) {
        String inputFile = "one.txt";
        String outputFile = "two.txt";

        try (
            BufferedInputStream bis = new BufferedInputStream(new FileInputStream(inputFile));
            BufferedOutputStream bos = new BufferedOutputStream(new FileOutputStream(outputFile));
        ) {
            int data;
            while ((data = bis.read()) != -1) {
                bos.write(data);
            }
            System.out.println("File copied successfully.");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
