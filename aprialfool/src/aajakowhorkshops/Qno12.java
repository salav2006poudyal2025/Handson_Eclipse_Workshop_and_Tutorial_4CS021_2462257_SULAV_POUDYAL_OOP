//10.	Create an interface LivingBeing
//11.	 Create an method void specialFeature()
//Classes
//12.	Create 2 classes Fish and Bird that implements LivingBeing
//13.	The specialFeature should display special features of the respective class animal.

package aajakowhorkshops;
interface LivingBeing {
    void specialFeature();
}
class Fish implements LivingBeing {
    @Override
    public void specialFeature() {
        System.out.println("Fish can breathe underwater using gills.");
    }
}
class Bird implements LivingBeing {
    @Override
    public void specialFeature() {
        System.out.println("Birds can fly using their wings.");
    }
}
public class Qno12 {
    public static void main(String[] args) {
        LivingBeing fish = new Fish();
        LivingBeing bird = new Bird();
        fish.specialFeature();
        bird.specialFeature();
    }
}
