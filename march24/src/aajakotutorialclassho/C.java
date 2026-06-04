//Multilevel Inheritance:
//7.	Create a class A with a method display() that prints "Class A".
//8.	Create a subclass B that inherits from A and overrides display() to print "Class B".
//9.	Create another subclass C that inherits from B and overrides display() to print "Class C".
//10.	Create an object of class C and call its display() method.

package aajakotutorialclassho;

class A {
    public void display() {
        System.out.println("class A");
    }
}

class B extends A {
    public void display() {
        System.out.println("class B");
    }
}

class C extends B {
    public void display() {
        System.out.println("class C");
    }

    public static void main(String[] args) {
        // Creating an object of class C
        C obj = new C();
        
        // Calling the display method
        obj.display(); // This will print "class C"
    }
}
