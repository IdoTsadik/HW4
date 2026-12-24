package il.ac.tau.cs.software1.starfleet.view;

/*
 * What the user filled in the "Commission Ship" form. DO NOT CHANGE THIS FILE.
 *
 * A form is only data that came from the screen. It is not a ship: turning it into a ship
 * is the job of the controller.
 */
public class ShipForm {

	// The classes of ships that the user can choose from
	public static final String[] SHIP_CLASSES = {
			"TransportShip", "Fighter", "Bomber", "StealthCruiser", "ColonialViper", "CylonRaider"
	};

	public String shipClass;     // one of SHIP_CLASSES
	public String name;
	public int commissionYear;
	public float maximalSpeed;

	public ShipForm(String shipClass, String name, int commissionYear, float maximalSpeed) {
		this.shipClass = shipClass;
		this.name = name;
		this.commissionYear = commissionYear;
		this.maximalSpeed = maximalSpeed;
	}
}
