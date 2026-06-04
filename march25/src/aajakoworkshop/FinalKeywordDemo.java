package aajakoworkshop;

final class FinalClass {
 void display() {
     System.out.println("This is a final class.");
 }
}

//class SubClass extends FinalClass { } // ❌ Compiler Error

//Class with a final method
class ParentClass {
 // Final method that cannot be overridden
 final void finalMethod() {
     System.out.println("This is a final method.");
 }
}

class ChildClass extends ParentClass {
 // void finalMethod() {  // ❌ Compiler Error
 //     System.out.println("Trying to override final method.");
 // }
}

public class FinalKeywordDemo {
 public static void main(String[] args) {
     FinalClass obj1 = new FinalClass();
     obj1.display();

     ParentClass obj2 = new ParentClass();
     obj2.finalMethod();
 }
}
