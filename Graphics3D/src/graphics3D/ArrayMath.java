package graphics3D;
/*
 * The ArrayMath class is where all the array functions are stored, the Array's library didin't did anything I wanted so I made this instead.
 */
public class ArrayMath {
	
	// The copyArray() functions copy an array without referencing to the original array, this avoids references related bugs.
	public static double[] copyArray(double[] array) {
		double[] newArray;
		newArray = new double[array.length];
		for (int i = 0; i < newArray.length; i++) {
			newArray[i] = array[i];
		}
		return newArray;
	}
	
	public static double[][] copyArray(double[][] array) {
		double[][] newArray;
		newArray = new double[array.length][array[0].length];
		for (int i = 0; i < newArray.length; i++) {
			for (int j = 0; j < newArray[i].length; j++) {
				newArray[i][j] = array[i][j];
			}
		}
		return newArray;
	}
	
	public static double[][][] copyArray(double[][][] array) {
		double[][][] newArray;
		newArray = new double[array.length][array[0].length][array[0][0].length];
		for (int i = 0; i < newArray.length; i++) {
			for (int j = 0; j < newArray[i].length; j++) {
				for (int k = 0; k < newArray[i][j].length; k++) {
					newArray[i][j][k] = array[i][j][k];
				}
			}
		}
		return newArray;
	}
	
	// The copySizeArray() functions create an empty array with the same dimensions as the input array, these functions exist purely to make the code more readable.
	public static double[] copySizeArray(double[] array) {
		return new double[array.length];
	}
	
	public static double[][] copySizeArray(double[][] array) {
		return new double[array.length][array[0].length];
	}
	
	public static double[][][] copySizeArray(double[][][] array) {
		return new double[array.length][array[0].length][array[0][0].length];
	}
	
	// This function inverses a given matrix using the Gauss-Jordan method. https://www.scratchapixel.com/lessons/mathematics-physics-for-computer-graphics/matrix-inverse/matrix-inverse.html
	public static double[][] inverseMatrix(double[][] inputMatrix) {
		double[][] matrix = ArrayMath.copyArray(inputMatrix);
		double[][] inversedMatrix = new double[matrix.length][matrix[0].length];
		for (int i = 0; i < inversedMatrix.length; i++) inversedMatrix[i][i] = 1;
		
		// Step 1: ensure none of the pivots are zero, if so then swap it with a row that has a non zero value.
		for (int column = 0; column < matrix[0].length; column++) { // Loop over each column of the matrix
			
			// If the pivot value is zero, find the largest absolute value in that column and swap the rows where these values are found.
			if (matrix[column][column] == 0) {
				double[] temp; // Stores the row of a matrix temporarely
				double[] tempInv;
				int chosenSwapIndex = greatestAbsVal(matrix, column); // Stores the value of the index to be swapped.
				temp = matrix[chosenSwapIndex]; // Stores the row into temp.
				tempInv = inversedMatrix[chosenSwapIndex];
				
				// Swap the two rows.
				for (int i = 0; i < matrix[column].length; i++) matrix[chosenSwapIndex][i] = matrix[column][i];
				for (int i = 0; i < inversedMatrix[column].length; i++) inversedMatrix[chosenSwapIndex][i] = inversedMatrix[column][i];
				
				for (int i = 0; i < temp.length; i++) matrix[column][i] = temp[i];
				for (int i = 0; i < tempInv.length; i++) inversedMatrix[column][i] = tempInv[i];
			}
		}
		
		// Step 2: eliminate all the numbers underneath the pivot.
		double k;
		for (int column = 0; column < matrix[0].length; column++) { // Loop over each column
			for (int row = 0; row < matrix[0].length; row++) { // Loop over each row.
				if (row <= column) continue; // Check if the row is the same or is smaller than the column, if so skip it because the obtainable variable is not underneath the pivot.
				k = -(matrix[row][column] / matrix[column][column]);
				for (int i = 0; i < matrix[0].length; i++) { // Loop over all the coefficients within the same row
					matrix[row][i] -= k * matrix[row - 1][i]; // Subtract all the coefficients with k times the coefficient of the previous row.
					inversedMatrix[row][i] -= k * inversedMatrix[row - 1][i];
				}
			}
		}
		
		// Step 3: turn all the pivots to one
		for (int row = 0; row < matrix.length; row++) { // Loop over each row
			for (int column = 0; column < matrix[row].length; column++) { // Loop over each column
				
				// Divide the coefficient by the pivot of the corresponding row.
				matrix[row][column] /= matrix[row][row];
				inversedMatrix[row][column] /= matrix[row][row];
			}
		}
		
		// Step 4: eliminate all the numbers above the pivot.
		for (int row = 0; row < matrix.length; row++) { // Loop over all the rows
			for (int column = 0; column < matrix[row].length; column++) { // Loop over all the columns
				if (column >= row) continue; // Skip any coefficient that isin't above the pivot.
				double constant = matrix[row][column];
				for (int i = 0; i < matrix[row].length; i++) { // Loop over all the coefficients within the row
					
					// Modify all the coefficients within the row so that the target value can become 0
					matrix[row][i] -= matrix[column][i] * constant;
					inversedMatrix[row][i] -= inversedMatrix[column][i] * constant;
				}
			}
		}
		return inversedMatrix;
	}
		
	// This function gets the index of the row with the largest absolute value within a column.
	private static int greatestAbsVal(double[][] matrix, int column) {
		int largest = 0; // This value stores the index of the row with the largest absolute value, default is set to 0 (the first value of the column)
		
		// Loop over each value of the row
		for (int row = 1; row < matrix.length; row++) {
			if (Math.abs(matrix[row][column]) > matrix[largest][column]) largest = row;
		}
		
		// Return the index
		return largest;
	}
}
