package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A spaceship of any kind. DO NOT CHANGE THIS FILE.
 */
public interface Spaceship {

	// The name of the ship. It is unique: no two ships have the same name
	public String getName();

	// The year in which the ship was commissioned, in Earth years (for example, 2371)
	public int getCommissionYear();

	// The maximal speed of the ship, between 0 and 10
	public float getMaximalSpeed();

	// The fire power of the ship: every ship has a built-in fire power of 10,
	// and a battleship also has the fire power of the weapons that are installed on it
	public int getFirePower();

	// The crew members of the ship
	public Set<? extends CrewMember> getCrewMembers();

	// The total cost of maintaining the ship for a year.
	// It is computed in a different way for every kind of ship.
	public int getAnnualMaintenanceCost();
}
