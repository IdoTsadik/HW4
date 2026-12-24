package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

/*
 * A Cylon raider: a fast battleship whose crew members are all Cylons.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CylonRaider implements Spaceship {

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		// TODO (Question 2): implement
	}

	@Override
	public String getName() {
		// TODO (Question 2): implement
		return null;
	}

	@Override
	public int getCommissionYear() {
		// TODO (Question 2): implement
		return 0;
	}

	@Override
	public float getMaximalSpeed() {
		// TODO (Question 2): implement
		return 0;
	}

	@Override
	public int getFirePower() {
		// TODO (Question 2): implement
		return 0;
	}

	@Override
	public Set<? extends CrewMember> getCrewMembers() {
		// TODO (Question 2): implement
		return null;
	}

	@Override
	public int getAnnualMaintenanceCost() {
		// TODO (Question 2): implement
		return 0;
	}

	// The weapons that are installed on the ship
	public List<Weapon> getWeapon() {
		// TODO (Question 2): implement
		return null;
	}
}
