package aajakoworkshop;

import java.util.Scanner;

public class Qno3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter your marks: ");
        int marks = scanner.nextInt();
        
        String grade;
        if (marks >= 40 && marks < 50) {
            grade = "C";
        } 
        else if (marks >= 50 && marks < 60) {
            grade = "C+";
        } 
        else if (marks >= 60 && marks < 70) {
            grade = "B";
        } 
        else if (marks >= 70 && marks < 80) {
            grade = "B+";
        } 
        else if (marks >= 80 && marks < 90) {
            grade = "A";
        } 
        else if (marks >= 90) {
            grade = "A+";
        } 
        else {
            grade = "Fail"; 
        }

        System.out.println("Your grade is: " + grade);

        scanner.close();
    }
}