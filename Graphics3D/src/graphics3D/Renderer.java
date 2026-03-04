package graphics3D;

import java.util.List;
import java.util.ArrayList;

/*
 * The Renderer class is used to project triangles into 2d data to be used in drawing the triangles in the scene.
 */
public class Renderer {
	private static double canvasZ = -1; // The distance between the focal point and the canvas, negative values turn the view the other way.

	// Render an array of triangles
	public static double[][][] projectTriangles(double[][][] triangles, int screenWidth, int screenHeight) {
		double[][][] projectedTriangles = new double[triangles.length][3][2]; // Used to store the projected values.
		for (int triangle = 0; triangle < projectedTriangles.length; triangle++) { // Loop over each triangle
			for (int vertex = 0; vertex < projectedTriangles[triangle].length; vertex++) { // Loop over each vertex of a triangle.
				// Project the points p'x = px * p'z / pz
				projectedTriangles[triangle][vertex][0] = (triangles[triangle][vertex][0] * canvasZ) / triangles[triangle][vertex][2];
				projectedTriangles[triangle][vertex][1] = (triangles[triangle][vertex][1] * canvasZ) / triangles[triangle][vertex][2];
				
				// Normalize the verteces
				projectedTriangles[triangle][vertex][0] = (1 + projectedTriangles[triangle][vertex][0]) / 2;
				projectedTriangles[triangle][vertex][1] = (1 + projectedTriangles[triangle][vertex][1]) / 2;
				
				// Rasterize
				projectedTriangles[triangle][vertex][0] *= screenWidth;
				projectedTriangles[triangle][vertex][1] *= screenHeight;
			}
		}
		return projectedTriangles;
	}
	
	// Render all the objects within a list, input is a list of objects with the screen width and height in pixels.
	public static List<double[][][]> projectObjects(List<WorldObject> objects, int screenWidth, int screenHeight) {
		List<double[][][]> projectedObjects = new ArrayList<>();
		for (int object = 0; object < objects.size(); object++) {
			projectedObjects.add(projectTriangles(objects.get(object).getWorldSpace(), screenWidth, screenHeight));
		}
		return projectedObjects;
	}
}
