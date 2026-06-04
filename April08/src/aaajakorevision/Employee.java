//Create a Person class with the following attributes and methods:
//Attributes: name (String), age (int)
//Method: displayInfo() – prints "Name: <name>, Age: <age>"
//Create an Employee class that extends Person with:
//Attribute: salary (double)
//Override displayInfo1() to print "Salary: <salary>“
//Create an object of Employee and call the displayInfo() method and displayInfo1() method .

package aaajakorevision;

class Person {
	String name="salav"; int age=20;
	void displayinfo() {
		System.out.println("name: "+name);
		System.out.println("age: "+age);

	}
}

public class Employee extends Person	 {
	double salary=1000000;
	void displayinfo1() {
	System.out.println("salary: "+salary);
}
	
public static void main(String[] args) {
	Employee e = new Employee();
	e.displayinfo1();
	e.displayinfo();
	}
}