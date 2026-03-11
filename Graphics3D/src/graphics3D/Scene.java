package graphics3D;

import java.util.List;
import java.util.ArrayList;

/*
 * The Scene class is the scene of the 3d world where everything is.
 */
public class Scene {
	private List<WorldObject> objects = new ArrayList<>(); // Declare a new list of objects.
	private List<Camera> cameras = new ArrayList<>(); // Declare a new list of cameras.
	
	public List<WorldObject> getObjects() { return objects; }; // Return the objects.
	public List<Camera> getCameras() { return cameras; } // Return the cameras.
	
	// Constructor, I don't really remember why I added one but I'm sure it will be handy in the future.
	public Scene() {
		
	}
	
	// A method that adds an object to the list of objects.
	public void addObject(WorldObject object) {
		objects.add(object);
	}
	
	// A method that adds a camera to the list of cameras.
	public void addCamera(Camera camera) {
		cameras.add(camera);
	}
	
	// Initialize the scene
	public void initialize() {
		for (int object = 0; object < objects.size(); object++) { // Loop over all the objects within the scene.
			objects.get(object).start(); // Call the start method in all the objects.
		}
	}
	
	// the forward method calls all the update functions in the objects.
	public void forward() {
		// Go over all of the objects
		for (int object = 0; object < objects.size(); object++) {
			objects.get(object).update(); // Call the update method in all the objects.
		}
	}
}
