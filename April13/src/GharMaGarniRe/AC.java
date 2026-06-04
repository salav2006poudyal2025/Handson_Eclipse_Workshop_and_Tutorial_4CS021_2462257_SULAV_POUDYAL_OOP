package GharMaGarniRe;

interface RemoteControl {
 void powerOn();
 void powerOff();
}

class TV implements RemoteControl {
	String brand;
 
 public TV(String brand) {
     this.brand = brand;
 }
 
 @Override
 public void powerOn() {
     System.out.println(brand + " TV: Screen lights up, welcome message displayed");
 }
 
 @Override
 public void powerOff() {
     System.out.println(brand + " TV: Screen fades to black, standby light blinks");
 }
 
 public void changeChannel(int channel) {
     System.out.println(brand + " TV: Changing to channel " + channel);
 }
}

public class AC implements RemoteControl {
	String model;
 	int temperature;
 
 public AC(String model) {
     this.model = model;
     this.temperature = 24; // default temperature
 }
 
 @Override
 public void powerOn() {
     System.out.println(model + " AC: Compressor starts, fan begins spinning, cool air flows");
 }
 
 @Override
 public void powerOff() {
     System.out.println(model + " AC: Compressor stops, fan winds down, system shuts off");
 }
 
 public void setTemperature(int temp) {
     this.temperature = temp;
     System.out.println(model + " AC: Temperature set to " + temp + "°C");
 }

 public static void main(String[] args) {
     RemoteControl livingRoomTV = new TV("Sony");
     RemoteControl bedroomAC = new AC("Daikin");
     
     System.out.println("Turning devices on:");
     livingRoomTV.powerOn();
     bedroomAC.powerOn();
     
     System.out.println("\nUsing device-specific features:");
     ((TV)livingRoomTV).changeChannel(5);
     ((AC)bedroomAC).setTemperature(22);
     
     System.out.println("\nTurning devices off:");
     livingRoomTV.powerOff();
     bedroomAC.powerOff();
 }
}