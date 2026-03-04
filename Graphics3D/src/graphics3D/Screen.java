package graphics3D;

import javax.swing.JPanel;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Dimension;
import java.awt.Color;
import java.awt.geom.Path2D;
import java.util.List;

public class Screen extends JPanel {
	private List<double[][][]> objects;
	
	/*
	 * Constructors
	 */
	
	public Screen() {
		this.setPreferredSize(new Dimension(512, 512));
	}
	
	/*
	 * Methods
	 */
	
	// Draw all the objects
	public void drawObjects(List<double[][][]> objects) {
		this.objects = objects;
		repaint();
	}
	
	// paint
	@Override
	public void paint(Graphics graphics) {
		Graphics2D graphics2d = (Graphics2D) graphics; // Create a new Graphics2D to draw things with.
		
		// Draw a white rectangle over the screen
		graphics2d.setColor(new Color(255, 255, 255)); // Set the colour to white.
		graphics2d.fillRect(0, 0, getWidth(), getHeight()); // Cover the entire screen with a white rectangle.
		
		// Draw all of the objects
		graphics2d.setColor(new Color(0, 0, 0)); // Set the colour to black.
		for (double[][][] object : objects) { // Loop over each object within the list
			for (double[][] triangle : object) { // Loop over each triangle within the object.
				Path2D path = new Path2D.Double(); // Create a new path.
				
				// Draw the triangle's path.
				path.moveTo(triangle[0][0], triangle[0][1]);
				path.lineTo(triangle[1][0], triangle[1][1]);
				path.lineTo(triangle[2][0], triangle[2][1]);
				path.closePath(); // Go back to the first point and end the path.
				graphics2d.draw(path); // draw the triangle.
			}
		}
	}
}
