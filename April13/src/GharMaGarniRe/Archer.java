package GharMaGarniRe;

abstract class GameCharacter {
	String name;
 
 public GameCharacter(String name) {
     this.name = name;
 }
 
 public abstract void attack();
 public abstract void defend();
 
 public void displayCharacter() {
     System.out.println("Character: " + name);
 }
}

class Warrior extends GameCharacter {
 public Warrior(String name) {
     super(name);
 }
 
 @Override
 public void attack() {
     System.out.println(name + " the Warrior swings a mighty sword!");
 }
 
 @Override
 public void defend() {
     System.out.println(name + " raises a heavy shield to block attacks!");
 }
 
 public void berserkMode() {
     System.out.println(name + " enters berserk mode - attack power doubled!");
 }
}

public class Archer extends GameCharacter {
 public Archer(String name) {
     super(name);
 }
 
 @Override
 public void attack() {
     System.out.println(name + " the Archer fires a precise arrow!");
 }
 
 @Override
 public void defend() {
     System.out.println(name + " quickly dodges to avoid damage!");
 }
 
 public void stealthMode() {
     System.out.println(name + " becomes invisible to enemies!");
 }

public static void main(String[] args) {
     GameCharacter conan = new Warrior("Conan");
     GameCharacter legolas = new Archer("Legolas");
     
     conan.displayCharacter();
     legolas.displayCharacter();
     
     System.out.println("\nBattle begins!");
     conan.attack();
     legolas.attack();
     
     System.out.println("\nDefense maneuvers:");
     conan.defend();
     legolas.defend();
     
     System.out.println("\nSpecial abilities:");
     ((Warrior)conan).berserkMode();
     ((Archer)legolas).stealthMode();
 }
}