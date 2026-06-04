package aaajakoworkshop;

public class Box {
	    private int width, height, depth;

	    public Box(int length) {
	        this.width = this.height = this.depth = length;
	    }

	    public Box(int width, int height, int depth) {
	        this.width = width;
	        this.height = height;
	        this.depth = depth;
	    }

	    public Box() {
	        this.width = 10;
	        this.height = 8;
	        this.depth = 12;
	    }

	    public void getVolume() {
	        int volume = width * height * depth;
	        System.out.println("Volume: " + volume);
	    }

	    public static void main(String[] args) {
	        Box cube = new Box(5);
	        cube.getVolume();
	        
	        Box cuboid = new Box(4, 6, 8);
	        cuboid.getVolume();
	        
	        Box defaultBox = new Box();
	        defaultBox.getVolume();
	    }
	}

