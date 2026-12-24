package il.ac.tau.cs.software1.starfleet.model;

import java.util.ArrayList;
import java.util.List;

/*
 * The fleet of Starfleet Command: the ships that are in service right now.
 *
 * A fleet can be observed (the Observer design pattern): whoever wants to know when the fleet
 * changes adds a listener, and the fleet calls all of its listeners after every change.
 * The fleet does not know who its listeners are, or what they do.
 */
public class Fleet {

	// The ships of the fleet, in the order in which they were added
	private List<Spaceship> ships = new ArrayList<>();

	// TODO (Question 11): add a private field that holds the listeners of this fleet

	// Adds the given ship to the fleet, unless the fleet already has a ship that is equal to it.
	// Returns true if the ship was added.
	public boolean add(Spaceship ship) {
		if (ships.contains(ship)) {
			return false;
		}
		ships.add(ship);
		notifyListeners();
		return true;
	}

	// Removes the given ship from the fleet. Returns true if the ship was in the fleet.
	public boolean remove(Spaceship ship) {
		if (!ships.remove(ship)) {
			return false;
		}
		notifyListeners();
		return true;
	}

	// Returns a new list with the ships of the fleet, in the order in which they were added
	public List<Spaceship> getShips() {
		return new ArrayList<>(ships);
	}

	// Adds a listener: from now on, it is called after every change of the fleet
	public void addListener(FleetListener listener) {
		// TODO (Question 11): implement
	}

	// Calls all the listeners of the fleet, in the order in which they were added
	private void notifyListeners() {
		// TODO (Question 11): implement
	}
}
