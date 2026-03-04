package graphics3D;

import java.util.List;
import java.util.ArrayList;

/*
 * The Scene class is the scene of the 3d world where everything is.
 */
public class Scene {
	private List<WorldObject> objects = new ArrayList<>(); // Declare a new list of objects.
	
	public List<WorldObject> getObjects() { return objects; }; // Return the objects.
	
	// Constructor, I don't really remember why I added one but I'm sure it will be handy in the future.
	public Scene() {
		
	}
	
	// A method that adds an object to the list of objects.
	public void add(WorldObject object) {
		objects.add(object);
	}
	
	
	// Initialize the scene
	public void initialize() {
		for (int object = 0; object < objects.size(); object++) {
			objects.get(object).start();
		}
	}
	
	public void forward() {
		// Go over all of the objects
		for (int object = 0; object < objects.size(); object++) {
			objects.get(object).update();
			objects.get(object).move();
		}
	}
}
