package aaajakorevision;
interface Animal {void makeSound();}

class Cat implements Animal {
 Cat() {System.out.println("Cat Created");}

 public void makeSound() {
     System.out.println("Meow");
 }
}

public class Dog implements Animal {
	 Dog() {System.out.println("Dog Created");}

	 public void makeSound() {
	     System.out.println("Bark");
	 }

public static void main(String[] args) {
     Dog dog = new Dog();
     dog.makeSound();

     Cat cat = new Cat();
     cat.makeSound();
 }
}