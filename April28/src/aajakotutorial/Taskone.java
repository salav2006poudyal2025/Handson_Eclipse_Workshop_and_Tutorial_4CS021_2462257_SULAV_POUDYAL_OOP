package aajakotutorial;
import java.io.File;
import java.io.IOException;

public class Taskone {

	    public static void main(String[] args) {
	    	File myFile = new File("myFile.txt");

	         
	            try {
					if (myFile.createNewFile()) {
					    System.out.println("File created: " + myFile.getName());
					} else {
					    System.out.println("File already exists.");
					}
				} catch (IOException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}

	            System.out.println("File Name: " + myFile.getName());
	            System.out.println("Absolute Path: " + myFile.getAbsolutePath());
	            System.out.println("Writable: " + myFile.canWrite());
	            
	            if (myFile.delete()) {
	                System.out.println("\nFile deleted successfully: " + myFile.getName());
	            } else {
	                System.out.println("\nFailed to delete the file.");
	            }

}}