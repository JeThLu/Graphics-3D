package graphics3D;

/*
 * The World Object class is an abstract class to make objects which will populate the scenes.
 */
public abstract class WorldObject {
	protected double[][][] mesh;                 // [triangle][vertex][coordinate]
	protected double[][][] worldSpace;           // The triangles data after converting to world space;
	protected double[][] localCoordSys = new double[4][4]; // Stores the local coordinate systems matrix.
	
	/*
	 * Accessors and Mutators
	 */
	public double[][][] getMesh() { return mesh; }
	public double[][][] getWorldSpace() { return worldSpace; }
	public double[][] getLocalCoordSys() { return localCoordSys; }
	
	/*
	 * Constructors
	 */
	
	public WorldObject(double width, double height, double length) {
		// Set the default scale of the object to be 1x1x1.
		localCoordSys[0][0] = 1;
		localCoordSys[1][1] = 1;
		localCoordSys[2][2] = 1;
		localCoordSys[3][3] = 1;
		
		// Create a cube and change the offset so that 0, 0, 0 is in the middle of the cube
		mesh = buildCube(width, height, length);
		offsetMesh(-width / 2, -height / 2, -length / 2);
	}
	
	/*
	 * Methods
	 */
	
	// This method updates the worldSpace data
	public void updateWorldSpace() {
		worldSpace = ArrayMath.copySizeArray(mesh); // Set the size of the world space to be the same as the mesh.
		for (int triangle = 0; triangle < mesh.length; triangle++) { // Loop over all the triangles
			for (int vertex = 0; vertex < mesh[triangle].length; vertex++) { // Loop over all the vertexes.
				
				// Multiply the point with the local-to-world coordinate system.
				for (int i = 0; i < 3; i++) {
					for (int j = 0; j < 3; j++) {
						worldSpace[triangle][vertex][i] += mesh[triangle][vertex][j] * localCoordSys[j][i];
					}
					worldSpace[triangle][vertex][i] += localCoordSys[3][i];
				}
			}
		}
	}
	
	// This method will be called at each frame
	public void update() {
		
	}
	
	// This method should be called only once at the beginning
	public void start() {
		
	}
	
	// Offset the mesh, this is useful to change the point 0, 0, 0 of an object
	public void offsetMesh(double offsetX, double offsetY, double offsetZ) {
		for (int triangle = 0; triangle < mesh.length; triangle++) {
			for (int vertex = 0; vertex < mesh[triangle].length; vertex++) {
				mesh[triangle][vertex][0] += offsetX;
				mesh[triangle][vertex][1] += offsetY;
				mesh[triangle][vertex][2] += offsetZ;
			}
		}
	}
	
	// Builds a cube with the given width, height and length
	public double[][][] buildCube(double width, double height, double length) {
		double[][][] cube = new double[12][3][3];
		// CONTINUE: simplify code
		// This part of the code is just manually inputing all the triangles and then optimizing it. Each for loop is creating two opposing faces of the cube.
		for (int triangle = 0; triangle <= 3; triangle++) {
			double y = (triangle < 2) ? 0 : height;
			double x = (triangle % 2 == 0) ? width : 0;
			double z = (triangle % 2 == 0) ? 0 : length;
			cube[triangle][0][0] = 0;
			cube[triangle][0][1] = y;
			cube[triangle][0][2] = 0;
			cube[triangle][1][0] = x;
			cube[triangle][1][1] = y;
			cube[triangle][1][2] = z;
			cube[triangle][2][0] = width;
			cube[triangle][2][1] = y;
			cube[triangle][2][2] = length;
		}
		
		for (int triangle = 4; triangle <= 7; triangle++) {
			double x = (triangle < 6) ? 0 : width;
			double y = (triangle % 2 == 0) ? height : 0;
			double z = (triangle % 2 == 0) ? length : 0;
			cube[triangle][0][0] = x;
			cube[triangle][0][1] = 0;
			cube[triangle][0][2] = length;
			cube[triangle][1][0] = x;
			cube[triangle][1][1] = y;
			cube[triangle][1][2] = z;
			cube[triangle][2][0] = x;
			cube[triangle][2][1] = height;
			cube[triangle][2][2] = 0;
		}
		
		for (int triangle = 8; triangle <= 11; triangle++) {
			double z = (triangle < 10) ? 0 : length;
			double x = (triangle % 2 == 0) ? 0 : width;
			double y = (triangle % 2 == 0) ? height : 0;
			cube[triangle][0][0] = 0;
			cube[triangle][0][1] = 0;
			cube[triangle][0][2] = z;
			cube[triangle][1][1] = y;
			cube[triangle][1][0] = x;
			cube[triangle][1][2] = z;
			cube[triangle][2][0] = width;
			cube[triangle][2][1] = height;
			cube[triangle][2][2] = z;
		}
		
		return cube;
	}
}