package aaajakoworkshop9;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Student {
     String firstName;
     String lastName;
     String address;
     String contactNumber;
     String semester;

    public Student(String firstName, String lastName, String address, String contactNumber, String semester) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.address = address;
        this.contactNumber = contactNumber;
        this.semester = semester;
    }

    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public String getAddress() { return address; }
    public String getContactNumber() { return contactNumber; }
    public String getSemester() { return semester; }
}

public class StudentCSVProcessor {
    public static void main(String[] args) {
        List<Student> students = getStudentInfoFromUser();
        writeStudentsToCSV(students, "students.csv");
        
        exportCSVColumnsToFiles("students.csv");
    }

    private static List<Student> getStudentInfoFromUser() {
        List<Student> students = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("Enter student information (leave firstName blank to finish):");
        
        while (true) {
            System.out.println("\nStudent " + (students.size() + 1));
            System.out.print("First Name: ");
            String firstName = scanner.nextLine().trim();
            if (firstName.isEmpty()) {
                break;
            }
            
            System.out.print("Last Name: ");
            String lastName = scanner.nextLine().trim();
            
            System.out.print("Address: ");
            String address = scanner.nextLine().trim();
            
            System.out.print("Contact Number: ");
            String contactNumber = scanner.nextLine().trim();
            
            System.out.print("Semester: ");
            String semester = scanner.nextLine().trim();
            
            students.add(new Student(firstName, lastName, address, contactNumber, semester));
        }
        
        return students;
    }

    private static void writeStudentsToCSV(List<Student> students, String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            writer.println("FIRST_NAME,LAST_NAME,ADDRESS,CONTACT_NUMBER,SEMESTER");
            
            for (Student student : students) {
                writer.println(String.join(",",
                    student.getFirstName(),
                    student.getLastName(),
                    student.getAddress(),
                    student.getContactNumber(),
                    student.getSemester()
                ));
            }
            System.out.println("Student data written to " + filename);
        } catch (IOException e) {
            System.err.println("Error writing to CSV file: " + e.getMessage());
        }
    }

    private static void exportCSVColumnsToFiles(String csvFilename) {
        try (BufferedReader reader = new BufferedReader(new FileReader(csvFilename))) {
            String headerLine = reader.readLine();
            if (headerLine == null) {
                System.err.println("CSV file is empty");
                return;
            }
            
            String[] headers = headerLine.split(",");
            List<PrintWriter> writers = new ArrayList<>();
            
            for (String header : headers) {
                String outputFilename = header.trim() + ".txt";
                writers.add(new PrintWriter(new FileWriter(outputFilename)));
            }
            
            String line;
            while ((line = reader.readLine()) != null) {
                String[] values = line.split(",");
                for (int i = 0; i < values.length && i < writers.size(); i++) {
                    writers.get(i).println(values[i].trim());
                }
            }
            
            for (PrintWriter writer : writers) {
                writer.close();
            }
            
            System.out.println("CSV data exported to separate text files successfully");
        } catch (IOException e) {
            System.err.println("Error processing CSV file: " + e.getMessage());
        }
    }
}