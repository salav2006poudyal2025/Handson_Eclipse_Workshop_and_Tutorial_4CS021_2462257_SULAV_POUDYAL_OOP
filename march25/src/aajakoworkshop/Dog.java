//Basic Inheritance(Single Inheritance):
//1.	Create a class Animal with properties like name and age. Create a subclass Dog that inherits from Animal and adds a property breed. Demonstrate the use of constructors in both the Animal and Dog classes.
package aajakoworkshop;

class Animal {
    String name; int age;
    
    Animal(String name, int age) {
        this.name = name; this.age = age;
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class Dog extends Animal {
    String breed;
    
    Dog(String name, int age, String breed) {
        super(name, age);
        this.breed = breed;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("Breed: " + breed);
    }

    public static void main(String[] args) {
        Dog dog = new Dog("stella", 13, "Golden Retriever");
        dog.displayInfo();
    }
}
