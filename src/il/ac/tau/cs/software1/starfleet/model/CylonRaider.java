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
public class CylonRaider extends myAbstractBattleShip {
	private static final int BASE_COST = 3500;
	private static final int PRICE_PER_CREW_MEMBER = 500;
	private static final int PRICE_PER_ENGINE =1200;

	public CylonRaider(String name, int commissionYear, float maximalSpeed, Set<Cylon> crewMembers,
			List<Weapon> weapons) {
		super(name, commissionYear, maximalSpeed, crewMembers, weapons);

	}
	@Override
	public int getAnnualMaintenanceCost() {
		return BASE_COST + getWeaponsCost() + PRICE_PER_CREW_MEMBER * getCrewMembers().size() + (int)(PRICE_PER_ENGINE * getMaximalSpeed());
	}

		
}
