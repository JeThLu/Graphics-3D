package graphics3D;

/*
 * The World Object class is an abstract class to make objects which will populate the scenes.
 */
public abstract class WorldObject {
	protected double[][][] mesh;                 // [triangle][vertex][coordinate]
	protected double[][][] worldSpace;           // The triangles data after converting to world space;
	protected double[] position = new double[3]; // Stores the position of the object [X, Y, X]
	
	/*
	 * Accessors and Mutators
	 */
	public double[][][] getMesh() { return mesh; }
	public double[][][] getWorldSpace() {return worldSpace; }
	public double[] getPosition() { return position; }
	public void setPosition(double[] position) { this.position = position; }
	
	/*
	 * Constructors
	 */
	
	public WorldObject(double width, double height, double length) {
		// Create a cube and change the offset so that 0, 0, 0 is in the middle of the cube
		mesh = buildCube(width, height, length);
		offsetMesh(-width / 2, -height / 2, -length / 2);
	}
	
	/*
	 * Methods
	 */
	
	// This method will be called at each frame
	public void update() {
		
	}
	
	// This method should be called only once at the beginning
	public void start() {
		
	}
	
	// Move the object to the current position in world space
	public void move() {
		worldSpace = new double[mesh.length][3][3];
		for (int triangle = 0; triangle < mesh.length; triangle++) {
			for (int vertex = 0; vertex < mesh[triangle].length; vertex++) {
				for (int position = 0; position < mesh[triangle][vertex].length; position++) {
					worldSpace[triangle][vertex][position] = mesh[triangle][vertex][position] + this.position[position];
				}
			}
		}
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