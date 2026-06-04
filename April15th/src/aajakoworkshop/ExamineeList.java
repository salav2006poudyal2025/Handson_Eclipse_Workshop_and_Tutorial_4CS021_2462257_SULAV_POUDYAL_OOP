//1.Create an ArrayList to store the names of students in a class. Add, remove, and print the list of students.
//●	Initialize an empty ArrayList to store examinee names.
//●	Add the names of five examinee participating in the exam to the ArrayList.
//●	Remove the name of the examinee who withdrew from the exam.
//●	Print the updated list of participants.
package aajakoworkshop;
import java.util.ArrayList;
public class ExamineeList {
    public static void main(String[] args) {
        ArrayList<String> students = new ArrayList<>();
        students.add("Alice");
        students.add("Bob");
        students.add("Charlie");
        students.add("Diana");
        students.add("Ethan");
        students.remove("Charlie");
        System.out.println("Updated List of Examinees: " + students);
    }
}
