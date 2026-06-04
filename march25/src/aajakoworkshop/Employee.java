package aajakoworkshop;

class Person {
    protected String address;

    public Person(String address) {
        this.address = address;
    }
}

public class Employee extends Person {
    private String department;

    public Employee(String address, String department) {
        super(address);
        this.department = department;
    }

    public void displayDetails() {
        System.out.println("Address: " + address);
        System.out.println("Department: " + department);
    }

    public static void main(String[] args) {
        Employee employee = new Employee("123 Main St, City", "Software Development");
        employee.displayDetails();
    }
}

