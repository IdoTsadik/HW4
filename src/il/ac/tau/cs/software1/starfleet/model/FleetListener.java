package il.ac.tau.cs.software1.starfleet.model;

/*
 * Somebody who wants to know when a fleet changes. DO NOT CHANGE THIS FILE.
 *
 * This is a functional interface (it has a single method), so a lambda expression can be
 * used wherever a FleetListener is expected.
 */
public interface FleetListener {

	// Called after a ship was added to the fleet, and after a ship was removed from it
	public void fleetChanged();
}
