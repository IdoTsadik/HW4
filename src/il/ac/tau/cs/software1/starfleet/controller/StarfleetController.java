package il.ac.tau.cs.software1.starfleet.controller;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.*;

/*
 * The controller of Starfleet Command: it connects the model (a Fleet) with the view.
 *
 * The model does not know that a view exists, and the view does not know what to do with the
 * fleet. The controller is the only one that knows both: it tells the view what to show, and
 * it decides what happens to the fleet when the user asks for something.
 */
public class StarfleetController {

	private Fleet fleet;
	private StarfleetView view;

	public StarfleetController(Fleet fleet, StarfleetView view) {
		this.fleet = fleet;
		this.view = view;

		// TODO (Question 13): add a listener to the fleet, and show the fleet in the view

		// TODO (Question 14): set the three callbacks of the view
	}

	// Shows the current state of the fleet in the view: the ships, and the status line
	public void refresh() {
		// TODO (Question 13): implement
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		// TODO (Question 14): implement
	}

	// The user asked to decommission the given ship (null if no ship was selected)
	public void decommission(Spaceship ship) {
		// TODO (Question 14): implement
	}

	// The user asked for the official fleet report
	public void report() {
		// TODO (Question 14): implement
	}
}
