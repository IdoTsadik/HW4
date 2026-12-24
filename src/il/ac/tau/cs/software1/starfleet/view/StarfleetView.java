package il.ac.tau.cs.software1.starfleet.view;

import java.util.List;

import il.ac.tau.cs.software1.starfleet.model.Spaceship;

/*
 * The view of Starfleet Command, as the controller sees it. DO NOT CHANGE THIS FILE.
 *
 * The controller does not know that the view is a window with a table and buttons: it only
 * knows this interface. This is why the controller can be tested without a screen, with a
 * "fake" view that only remembers what it was asked to show (see FakeView, under test/).
 */
public interface StarfleetView {

	// ---------------------------------------------------- what the view shows

	// Shows the given ships (and only them) in the table of ships, in the order of the list
	public void showShips(List<Spaceship> ships);

	// Shows the given text in the status bar
	public void showStatus(String status);

	// Shows the given report (plain text) to the user
	public void showReport(String report);

	// Shows the given error message to the user
	public void showError(String message);

	// ---------------------------------------------------- what the user asks for

	// The given callback is called when the user fills the "Commission Ship" form and confirms.
	// It gets the form that the user filled.
	public void setCommissionCallback(ViewCallback<ShipForm> callback);

	// The given callback is called when the user asks to decommission a ship.
	// It gets the ship that is selected in the table, or null if no ship is selected.
	public void setDecommissionCallback(ViewCallback<Spaceship> callback);

	// The given callback is called when the user asks for the official fleet report.
	// (Runnable is a functional interface of Java: its single method, run(), has no
	// parameters and returns nothing.)
	public void setReportCallback(Runnable callback);
}
