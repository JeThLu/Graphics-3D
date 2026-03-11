package graphics3D;

import java.util.List;
import java.util.ArrayList;

public class Camera {
	private double[][] localCoordSys = new double[4][4]; // Stores the matrix of the local coordinate system.
	private int pixelWidth; // Stores the width of the screen in pixels.
	private int pixelHeight; // Stores the height of the screen in pixels.
	private double canvasWidth; // Stores the width of the canvas.
	private double canvasHeight; // Stores the height of the canvas.
	private double canvasDepth; // Stores the distance between the canvas and the focal point.
	
	// This constructor simply calls the other constructor and passes it the values 2, 2, 1.
	public Camera() {
		this(2, 2, 1);
	}
	
	// This constructor takes the width and height of the camera as well as the distance between the canvas and the focal point.
	public Camera(double canvasWidth, double canvasHeight, double canvasDepth) {
		this.canvasWidth = canvasWidth;
		this.canvasHeight = canvasHeight;
		this.canvasDepth = canvasDepth;
		
		// Set the pivot coefficients as one, this is so that the math can work and not garble garbage.
		localCoordSys[0][0] = 1;
		localCoordSys[1][1] = 1;
		localCoordSys[2][2] = 1;
		localCoordSys[3][3] = 1;
	}
	
	// Accessors and mutators
	public void setPixelWidth(int pixelWidth) { this.pixelWidth = pixelWidth; }
	public void setPixelHeight(int pixelHeight) { this.pixelHeight = pixelHeight; }
	
	// This method projects the objects unto a canvas.
	public List<double[][][]> projectObjects(List<WorldObject> objects) {
		List<double[][][]> points = new ArrayList<>(); // Create a new list of points which will hold the projected data.
		List<double[][][]> cameraSpace = new ArrayList<>(); // Create a new list of objects with there data converted to camera space.
		double[][] worldToCamera = ArrayMath.inverseMatrix(localCoordSys); // This stores the inverse matrix of the local coordinate system of the camera to convert objects to camera space.
		
		// Convert data to camera space
		for (int object = 0; object < objects.size(); object++) { // Loop over all the objects.
			objects.get(object).updateWorldSpace(); // Convert all the objects from local space to world space.
			double[][][] temp = objects.get(object).getWorldSpace(); // This array is just to make the code more readable, it stores the world space of the object.
			cameraSpace.add(ArrayMath.copySizeArray(temp)); // Add an array of the same dimensions as the temp array.
			
			for (int triangle = 0; triangle < cameraSpace.get(object).length; triangle++) { // Loop over every triangle.
				for (int vertex = 0; vertex < cameraSpace.get(object)[triangle].length; vertex++) { // Loop over every vertex.
					
					// This part of the code multiplies the temp array with the worldToCamera array (ignoring the fourth row and column) and adds the position.
					for (int i = 0; i < 3; i++) {
						for (int j = 0; j < 3; j++) cameraSpace.get(object)[triangle][vertex][i] += temp[triangle][vertex][j] * worldToCamera[j][i];
						cameraSpace.get(object)[triangle][vertex][i] += worldToCamera[3][i];
														
					}
				}
			}
		}
		
		// Project
		for (int object = 0; object < cameraSpace.size(); object++) { // Loop over all the objects
			points.add(new double[cameraSpace.get(object).length][3][2]); // Creates a new array to store 2D values.
			
			for (int triangle = 0; triangle < points.get(object).length; triangle++) { // Loop over all the triangles within the object.
				for (int vertex = 0; vertex < points.get(object)[triangle].length; vertex++) { // Loop over all the vertexes in the triangle.
					// These values are purely to make the code readable. They represent the xyz values of the vertex to be projected.
					double x = cameraSpace.get(object)[triangle][vertex][0];
					double y = cameraSpace.get(object)[triangle][vertex][1];
					double z = cameraSpace.get(object)[triangle][vertex][2];
					
					// Project the point.
					points.get(object)[triangle][vertex][0] = (x * -canvasDepth) / z;
					points.get(object)[triangle][vertex][1] = (y * -canvasDepth) / z;
					
					// Normalize the point.
					points.get(object)[triangle][vertex][0] = (points.get(object)[triangle][vertex][0] + canvasWidth / 2) / canvasWidth;
					points.get(object)[triangle][vertex][1] = (points.get(object)[triangle][vertex][1] + canvasHeight / 2) / canvasHeight;
					
					// Raster
					points.get(object)[triangle][vertex][0] *= pixelWidth;
					points.get(object)[triangle][vertex][1] *= pixelHeight;
				}
			}
		}
		
		// Return the final points
		return points;
	}
}
