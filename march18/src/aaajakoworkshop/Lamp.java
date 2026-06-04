package aaajakoworkshop;

public class Lamp {

		    private boolean isOn;

		    public void turnOn() {
		        isOn = true;
		        System.out.println("The lamp is now ON.");
		    }

		    public void turnOff() {
		        isOn = false;
		        System.out.println("The lamp is now OFF.");
		    }

		    public void getStatus() {
		        if (isOn) {
		            System.out.println("The lamp is currently ON.");
		        } else {
		            System.out.println("The lamp is currently OFF.");
		        }
		    }

		    public static void main(String[] args) {
		        Lamp myLamp = new Lamp();
		        myLamp.turnOn();
		        myLamp.getStatus();
		        myLamp.turnOff();
		        myLamp.getStatus();
		    }
		}

