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
		fleet.addListener(() -> refresh());
		refresh();

		view.setCommissionCallback((form) -> commission(form));
   	 	view.setDecommissionCallback((ship) -> decommission(ship));
    	view.setReportCallback(() -> report());

	}

	// Shows the current state of the fleet in the view: the ships, and the status
	// line
	public void refresh() {
		view.showShips(fleet.getShips());
		view.showStatus("Ships: " + fleet.getShips().size() + " | Crew members: "
				+ StarfleetManager.getTotalNumberOfFleetCrewMembers(fleet.getShips()) + " | Annual maintenance cost: "
				+ StarfleetManager.getTotalMaintenanceCost(fleet.getShips()));
	}

	// The user filled the "Commission Ship" form
	public void commission(ShipForm form) {
		if (form.name.isEmpty()) {
			view.showError("A ship must have a name");
			return;
		}
		Spaceship ship = ShipFactory.create(form);
		if (!(fleet.add(ship))) {
			view.showError("The fleet already has a ship named " + ship.getName());
		}

	}

	// The user asked to decommission the given ship (null if no ship was selected)
	public void decommission(Spaceship ship) {
		if (ship == null) {
			view.showError("No ship is selected");
			return;
		}
		fleet.remove(ship);
	}

	// The user asked for the official fleet report
	public void report() {
		view.showReport(StarfleetReport.create(fleet.getShips()));
	
	}
}
