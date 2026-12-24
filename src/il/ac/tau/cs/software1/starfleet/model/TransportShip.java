package il.ac.tau.cs.software1.starfleet.model;

import java.util.Set;

/*
 * A transport ship: carries cargo and passengers between space stations.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class TransportShip implements Spaceship {

	public TransportShip(String name, int commissionYear, float maximalSpeed, Set<CrewMember> crewMembers, int cargoCapacity, int passengerCapacity) {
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

	// How much cargo the ship can carry, in megatons
	public int getCargoCapacity() {
		// TODO (Question 2): implement
		return 0;
	}

	// How many passengers the ship can carry
	public int getPassengerCapacity() {
		// TODO (Question 2): implement
		return 0;
	}

	// TODO (Question 3): ships also need toString, equals and hashCode.
	// Decide in which classes they should be written.
}
