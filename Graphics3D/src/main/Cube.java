package main;

import graphics3D.WorldObject;

/*
 * The Cube class is a WorldObject that's a 1x1x1 cube and will be used for testing the 3d renderer.
 */
public class Cube extends WorldObject {
	private int direction = 1; // This variable holds the x direction the cube will be going towards.
	
	// The Cube constructor builds a 1x1x1 cube using the WorldObject constructor
	public Cube() {
		super(1, 1, 1);
	}
	
	// Set the position of the cube to the desired place.
	@Override
	public void start() {
		localCoordSys[3][2] = -4; // Set the z coordinate to -4
	}
	
	// This method is called every frame.
	@Override
	public void update() {
		localCoordSys[3][0] += (double) direction * Timer.getDeltaTime(); // Move the cube in the x direction in respects to the time per seconds.
		
		// if the cube is past x = 3, then put it back to 3 and change it's direction to the opposite direction.
		if (localCoordSys[3][0] > 3) {
			localCoordSys[3][0] = 3;
			direction *= -1;
		}
		
		// Same as last except prevent the cube from going past x = -3 instead of 3.
		if (localCoordSys[3][0] < -3) {
			localCoordSys[3][0] = -3;
			direction *= -1;
		}
	}
}
