package GharMaGarniRe;

class Animal {
	     String name;
	     int age;

public Animal(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

public void displayInfo() {
	        System.out.println("Animal Name: " + name);
	        System.out.println("Animal Age: " + age);
	    }
	}

public class Dog extends Animal {
	    private String breed;

public Dog(String name, int age, String breed) {
	        super(name, age); 
	        this.breed = breed;
	    }

	    @Override
	    public void displayInfo() {
	        super.displayInfo(); 
	        System.out.println("Dog Breed: " + breed);
	    }

public static void main(String[] args) {
	        Dog myDog = new Dog("Buddy", 3, "Golden Retriever");
	        myDog.displayInfo();
	    }
	}



//class Animal {
// protected String name;
//
// public Animal(String name) {
//     this.name = name;
//     System.out.println("Animal constructor called. Name: " + name);
// }
//}
//
//class Dog extends Animal {
//  String breed;
//
// public Dog(String name, String breed) {
//     super(name);  
//     this.breed = breed;
//     System.out.println("Dog constructor called. Breed: " + breed);
// }
//
// public void displayInfo() {
//     System.out.println("Dog's Name: " + name);
//     System.out.println("Dog's Breed: " + breed);
// }
//
// public static void main(String[] args) {
//     Dog myDog = new Dog("Rocky", "German Shepherd");
//
//     System.out.println("\nDisplaying Dog Info:");
//     myDog.displayInfo();
// }
//}
