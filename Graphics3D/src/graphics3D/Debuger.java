package graphics3D;

public class Debuger {
	public static void printArray(double[] array) {
		for (double num : array) {
			System.out.print(num + " ");
		}
		System.out.println();
	}
	
	public static void printArray(double[][] array) {
		for (double[] arr : array) {
			printArray(arr);
		}
		System.out.println();
	}
	
	public static void printArray(double[][][] array) {
		System.out.println("START");
		for (double[][] arr2d : array) {
			printArray(arr2d);
		}
		System.out.println("END");
		System.out.println();
	}
}
