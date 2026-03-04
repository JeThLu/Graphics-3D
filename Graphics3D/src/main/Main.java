package main;

import graphics3D.Window;
import graphics3D.Scene;
import graphics3D.Renderer;
import java.util.List;

/*
 * The Main class is the class containing the main method. It's where the classes are declared and the main loop of the game is.
 */
public class Main {
	public static void main(String[] args) {
		List<double[][][]> projectedPoints; // A list containing a 3D array, the first holds triangles, the second vertexes, the third xyz coordinates.
		Window window = new Window(); // Create a new window
		Timer timer = new Timer(); // Create a new timer
		Scene scene = new Scene(); // Create a new scene.
		Cube cube = new Cube(); // Create a new cube.
		boolean gameRunning = true; // this is useless, but it may have a point in the future.
		
		scene.add(cube); // add the cube to the scene.
		scene.initialize(); // Initialize all the objects within the scene
		
		// While loop to update the screen each frame.
		while (gameRunning) {
			timer.updateDeltaTime(); // update the timer to the current frame.
			scene.forward(); // update all the objects within the scene
			projectedPoints = Renderer.projectObjects(scene.getObjects(), window.screen.getWidth(), window.screen.getHeight()); // Render all the triangles within the scene and store it.
			window.screen.drawObjects(projectedPoints); // Draw all the rendered triangles.
		}
	}
}
