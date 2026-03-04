package main;

/*
 * The Timer class is to provide the time in between frames in seconds
 */

public class Timer {
	private static double prevFrame; // Hold the time in nanoseconds of the previous frame.
	private static double currentFrame; // Hold the time in nanoseconds of the current frame.
	private static double deltaTime; // Hold the delta time in seconds of the in-between frames.
	
	// The constructor, initializes prevFrame with current time.
	public Timer() {
		prevFrame = System.nanoTime();
	}
	
	// Update the delta time
	public void updateDeltaTime() {
		currentFrame = System.nanoTime(); // Get the current time and store it.
		deltaTime = (currentFrame - prevFrame) / 1000000000L; // Calculate the delta time with the difference in-between frames divided by 1 billion to convert to seconds.
		prevFrame = currentFrame; // currentFrame now becomes prevFrame for use in the next frame.
	}
	
	public static double getDeltaTime() { return deltaTime; } // return the delta time.
}
