//Rewrite the program from Question no 5 using BufferReader and BufferWriter.
package aaajakoworkshop9;

import java.io.*;
import java.util.*;

public class Studentsss {
    String firstName;
    String lastName;
    String address;
    String contactNumber;
    int semester;

    public Studentsss(String firstName, String lastName, String address, String contactNumber, int semester) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.semester = semester;
    }

    public String toCSV() {
        return firstName + "," + lastName + "," + address + "," + contactNumber + "," + semester;
    }

    private static Studentsss readStudentDetails(BufferedReader reader) throws IOException {
        System.out.print("Enter First Name: ");
        String firstName = reader.readLine();

        System.out.print("Enter Last Name: ");
        String lastName = reader.readLine();

        System.out.print("Enter Address: ");
        String address = reader.readLine();

        System.out.print("Enter Contact Number: ");
        String contactNumber = reader.readLine();

        int semester = 0;
        boolean validSemester = false;
        while (!validSemester) {
            try {
                System.out.print("Enter Semester: ");
                semester = Integer.parseInt(reader.readLine());
                validSemester = true; 
            } catch (NumberFormatException e) {
                System.out.println("Invalid input! Please enter a valid semester number.");
            }
        }

        return new Studentsss(firstName, lastName, address, contactNumber, semester);
    }

    public static void main(String[] args) {
        BufferedReader reader = null;
        BufferedWriter writer = null;

        try {
            reader = new BufferedReader(new InputStreamReader(System.in));
            File file = new File("students.csv");

            if (!file.exists()) {
                file.createNewFile();
            }

            writer = new BufferedWriter(new FileWriter(file, true));

            if (file.length() == 0) {
                writer.write("FirstName,LastName,Address,ContactNumber,Semester\n");
            }

            String proceed = "y";
            while (proceed.equalsIgnoreCase("y")) {
                Studentsss student = readStudentDetails(reader);

                writer.write(student.toCSV());
                writer.newLine();

                System.out.print("Do you want to enter another student? (y/n): ");
                proceed = reader.readLine();
            }

            System.out.println("Student information has been saved to 'students.csv'.");

        } catch (IOException e) {
            System.out.println("Error occurred: " + e.getMessage());
        } finally {
            try {
                if (reader != null) {
                    reader.close();
                }
                if (writer != null) {
                    writer.close();
                }
            } catch (IOException e) {
                System.out.println("Error while closing resources: " + e.getMessage());
            }
        }
    }
}
