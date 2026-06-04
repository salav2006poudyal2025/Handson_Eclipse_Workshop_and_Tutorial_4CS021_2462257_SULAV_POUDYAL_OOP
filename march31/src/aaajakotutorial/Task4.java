package aaajakotutorial;
interface Employee {
    void printEmployeeId();abstract void printSalary();
}
class Manager implements Employee {
    @Override
    public void printEmployeeId() {
        System.out.println("Employee ID: 10");
    }

    @Override
    public void printSalary() {
        System.out.println("Employee Salary: 10");
    }
}
public class Task4 {
    public static void main(String[] args) {
        Manager m = new Manager();
        m.printEmployeeId();m.printSalary();
    }
}