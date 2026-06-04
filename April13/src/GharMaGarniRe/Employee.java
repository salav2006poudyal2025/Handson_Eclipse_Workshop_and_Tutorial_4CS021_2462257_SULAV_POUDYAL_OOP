package GharMaGarniRe;

class Persons {
	protected String address; 

public Persons(String address) {
     this.address = address;
 }
}

public class Employee extends Persons{
	String department;

 public Employee(String address, String department) {
     super(address); 
     this.department = department;
 }

 public void displayInfo() {
     System.out.println("Employee Address: " + address);
     System.out.println("Department: " + department);
 }

 public static void main(String[] args) {
     Employee emp = new Employee("Pokhara, Nepal", "IT");
     emp.displayInfo();
 }
}
