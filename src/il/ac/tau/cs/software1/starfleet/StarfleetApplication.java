package il.ac.tau.cs.software1.starfleet;

import javax.swing.SwingUtilities;

import il.ac.tau.cs.software1.starfleet.controller.StarfleetController;
import il.ac.tau.cs.software1.starfleet.model.Fleet;
import il.ac.tau.cs.software1.starfleet.model.Spaceship;
import il.ac.tau.cs.software1.starfleet.view.SwingStarfleetView;

/*
 * Starfleet Command: the program with the window. DO NOT CHANGE THIS FILE.
 *
 * This is where the three parts of the program meet: the model (a Fleet with the sample
 * ships), the view (a window) and the controller that connects them.
 */
public class StarfleetApplication {

	public static void main(String[] args) {
		// Swing asks that everything that touches the screen runs on its own thread;
		// invokeLater runs the given code there
		SwingUtilities.invokeLater(() -> {
			SwingStarfleetView.useTheClassicJavaLook();

			Fleet fleet = new Fleet();
			for (Spaceship ship : SampleFleet.create()) {
				fleet.add(ship);
			}
			SwingStarfleetView view = new SwingStarfleetView();
			new StarfleetController(fleet, view);

			view.setVisible(true);
		});
	}
}
