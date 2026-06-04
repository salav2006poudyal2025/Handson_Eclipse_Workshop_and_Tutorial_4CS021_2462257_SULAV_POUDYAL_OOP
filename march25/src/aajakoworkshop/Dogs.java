package aajakoworkshop;

class Animals {
    private String name;

    public Animals(String name) {
        this.name = name;
    }

    public void speak() {
        System.out.println(name + " makes a sound.");
    }

    public String getName() {
        return name;
    }
}

public class Dogs extends Animals {
    public Dogs(String name) {
        super(name);
    }

    public void speak() {
        System.out.println(getName() + " barks.");
    }

    public static void main(String[] args) {
        Dogs myDog = new Dogs("Buddy");
        myDog.speak();
    }
}
