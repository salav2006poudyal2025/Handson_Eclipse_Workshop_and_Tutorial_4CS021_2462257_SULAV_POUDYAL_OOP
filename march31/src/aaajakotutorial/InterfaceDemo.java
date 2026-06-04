package aaajakotutorial;
interface PowerOnOff {
 void turnOn();
 void turnOff();
}
interface DeviceInfo {
 void displayInfo();
}
interface ElectronicDevice extends PowerOnOff, DeviceInfo { }
class Television implements ElectronicDevice {
 @Override
 public void turnOn() {
     System.out.println("Television is now ON.");
 }

 @Override
 public void turnOff() {
     System.out.println("Television is now OFF.");
 }

 @Override
 public void displayInfo() {
     System.out.println("Television Brand: Samsung, Screen Size: 55 inches");
 }
}
public class InterfaceDemo {
 public static void main(String[] args) {
     Television tv = new Television();
     tv.displayInfo();
     tv.turnOn();
     tv.turnOff();
 }
}
