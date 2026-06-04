package aaajakoworkshop9;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

class StudentCSVWriter {
    String firstName;
    String lastName;
    String address;
    String contactNumber;
    int semester;

    public StudentCSVWriter(String firstName, String lastName, String address, String contactNumber, int semester) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.semester = semester;
    }

    public String toCSV() {
        return firstName + "," + lastName + "," + address + "," + contactNumber + "," + semester;
    }

    public void saveToCSV(String filename) {
        try {
            File file = new File(filename);
            boolean fileExists = file.exists();

            FileWriter writer = new FileWriter(file, true);

            if (!fileExists) {
                writer.append("First Name,Last Name,Address,Contact Number,Semester\n");
            }

            writer.append(this.toCSV()).append("\n");
            writer.close();

            System.out.println("Student information saved to " + filename);
        } catch (IOException e) {
            System.out.println("An error occurred while writing to the file.");
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter First Name: ");
        String firstName = scanner.nextLine();

        System.out.print("Enter Last Name: ");
        String lastName = scanner.nextLine();

        System.out.print("Enter Address: ");
        String address = scanner.nextLine();

        System.out.print("Enter Contact Number: ");
        String contactNumber = scanner.nextLine();

        System.out.print("Enter Semester: ");
        int semester = scanner.nextInt();

        StudentCSVWriter student = new StudentCSVWriter(firstName, lastName, address, contactNumber, semester);
        student.saveToCSV("students.csv");

        scanner.close();
    }
}
