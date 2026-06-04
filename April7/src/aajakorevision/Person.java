package aajakorevision;

public class Person {
	
	int unique_Id, age;
	String name, gender, city;
	
public static void main(String[] args) {
	Person person = new Person ();
	person.unique_Id=201;
	person.age=20;
	person.name="salav";
	person.gender="male";
	person.city="kathmandu";
	
	System.out.println("name:"+person.name);
	System.out.println("age:"+person.age);
	System.out.println("gender:"+person.gender);
	System.out.println("city:"+person.city);
	System.out.println("uniqueid:"+person.unique_Id);	
	}
}