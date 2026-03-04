package graphics3D;

import javax.swing.JFrame;

/*
 * The Window class is a JFrame which serves as the window of the project.
 */
public class Window extends JFrame {
	public Screen screen = new Screen(); // Create the screen where the output will be drawed unto.
	
	// The constructor for the class.
	public Window() {
		super("3D Graphics"); // Set the name of the window as 3D Graphics
		this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); // Shutdown the program when window is exited
		this.setSize(526, 549); // Set the startup size of the window
		this.add(screen); // Add the screen to the window.
		this.pack(); // Pack the window
		this.setLocationRelativeTo(null); // make it so that the window appears in the middle of the screen.
		this.setVisible(true); // make the window appear
	}
}
