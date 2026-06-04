//4.	Create a subclass Employee that inherits from Person and adds an attribute employeeId.
package aajakotutorialclassho;

class Person {
    String name = "salav";
    int age = 20;
}

public class Employee extends Person {
	
    int employeeId = 1001;
    
public static void main(String[] args) {
    	
        Employee e = new Employee();
        
        System.out.println("Employee name: " + e.name);
        System.out.println("Employee age: " + e.age);
        System.out.println("Employee ID: " + e.employeeId);
    }
}
