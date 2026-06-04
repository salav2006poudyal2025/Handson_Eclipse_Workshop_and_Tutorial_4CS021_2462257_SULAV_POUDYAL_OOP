package aaajakotutorial;
abstract class Parent {abstract void message ();}
class ChildClass1 extends Parent{	
	@Override
	void message() { System.out.println("sub class first");}
		
	}

class ChildClass2 extends Parent{
	void message() { System.out.println("sub class second");}
}
public class Task1 {
	public static void main (String[] args) {
		ChildClass1 c1 = new ChildClass1();
		c1.message();
		ChildClass2 c2 = new ChildClass2();
		c2.message();
		
	}
}
