//Interface
//7.	Create an interface Animal. The Animal interface has two methods eat() and walk()
//8.	Create another interface Printable. The Printable interface has a method called display();
//9.	Create a class Cow that implements the Animal and Printable interfaces

package aajakowhorkshops;
interface Animal {
    void eat();void walk();
}

interface PrintTable {
    void display();
}
public class Cow implements Animal, PrintTable {
public static void main(String[] args) {
        Cow cow = new Cow();
        cow.display();cow.eat();cow.walk();
    }

    @Override
public void display() {
        System.out.println("Color of cow is white");
    }

    @Override
public void eat() {
        System.out.println("Cow eats grass");
    }

    @Override
 public void walk() {
        System.out.println("Cow has 4 legs");
    }
}
