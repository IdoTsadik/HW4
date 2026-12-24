package il.ac.tau.cs.software1.starfleet.controller;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import il.ac.tau.cs.software1.starfleet.model.*;
import il.ac.tau.cs.software1.starfleet.view.ShipForm;

/*
 * Creates ships from the forms that the user fills. DO NOT CHANGE THIS FILE.
 *
 * The form has only a few fields, so a new ship gets the standard equipment of its class,
 * and it has no crew yet.
 */
public class ShipFactory {

	// The standard equipment of a new ship
	private static final int STANDARD_CARGO_CAPACITY = 1000;
	private static final int STANDARD_PASSENGER_CAPACITY = 500;
	private static final int STANDARD_NUMBER_OF_TECHNICIANS = 2;

	// Returns a new ship of the class that the form asks for
	public static Spaceship create(ShipForm form) {
		switch (form.shipClass) {
		case "TransportShip":
			return new TransportShip(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<CrewMember>(), STANDARD_CARGO_CAPACITY, STANDARD_PASSENGER_CAPACITY);
		case "Fighter":
			return new Fighter(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<CrewMember>(), standardWeapons());
		case "Bomber":
			return new Bomber(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<CrewMember>(), standardWeapons(), STANDARD_NUMBER_OF_TECHNICIANS);
		case "StealthCruiser":
			return new StealthCruiser(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<CrewMember>());
		case "ColonialViper":
			return new ColonialViper(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<CrewWoman>(), standardWeapons());
		case "CylonRaider":
			return new CylonRaider(form.name, form.commissionYear, form.maximalSpeed,
					new HashSet<Cylon>(), standardWeapons());
		default:
			throw new IllegalArgumentException("Unknown class of ships: " + form.shipClass);
		}
	}

	private static List<Weapon> standardWeapons() {
		List<Weapon> weapons = new ArrayList<>();
		weapons.add(new Weapon("Laser Cannons", 10, 100));
		return weapons;
	}
}
