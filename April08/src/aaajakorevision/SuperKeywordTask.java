package aaajakorevision;
class Person99 {
    String name;
    int age;

    public Person99(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public static class SuperKeywordTask extends Person99 {
        double salary;

        // Constructor
        public SuperKeywordTask(String name, int age, double salary) {
            super(name, age); // Calling the parent constructor
            this.salary = salary;
        }

        void displayInfo() {
            System.out.println("Salary: " + salary);
        }
    }

public static void main(String[] args) {
	SuperKeywordTask emp = new SuperKeywordTask("Alice", 30, 50000);
        emp.displayInfo();
    }
}
