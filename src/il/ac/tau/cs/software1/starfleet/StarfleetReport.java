package il.ac.tau.cs.software1.starfleet;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.SortedSet;
import java.util.TreeSet;

import il.ac.tau.cs.software1.starfleet.model.*;

/*
 * Writes the official report of Starfleet Command about a fleet. DO NOT CHANGE THIS FILE.
 *
 * The report is plain text. It uses all the methods of StarfleetManager, and most of the
 * methods of the ships and of the crew members, so it shows whether your model works as a whole.
 */
public class StarfleetReport {

	// Returns the text of the official report about the given fleet
	public static String create(Collection<Spaceship> fleet) {
		StringBuilder report = new StringBuilder();

		report.append("*** STARFLEET COMMAND OFFICIAL REPORT ***\n\n");

		report.append("Fleet ships sorted by fire power and commission year:\n");
		for (String shipDescription : StarfleetManager.getShipDescriptionsSortedByFirePowerAndCommissionYear(fleet)) {
			report.append(shipDescription).append("\n");
		}

		report.append("\n");
		report.append("Ship counts by type:\n");
		Map<String, Integer> instancesNumberPerClass = StarfleetManager.getInstanceNumberPerClass(fleet);
		List<String> sortedNames = new ArrayList<>(instancesNumberPerClass.keySet());
		Collections.sort(sortedNames);
		for (String spaceshipType : sortedNames) {
			report.append("\t" + instancesNumberPerClass.get(spaceshipType) + "\t" + spaceshipType + "\n");
		}

		report.append("\n");
		report.append("Weapon types:\n");
		SortedSet<String> weapons = new TreeSet<>(StarfleetManager.getFleetWeaponNames(fleet));
		for (String  weaponName: weapons) {
			report.append("\t" + weaponName + "\n");
		}

		report.append("\n");
		report.append("Highest ranking officer per ship:\n");
		Map<Officer,Spaceship> officersToShipsMap = StarfleetManager.getHighestRankingOfficerPerShip(fleet);
		SortedSet<Officer> sortedOfficers = new TreeSet<>(new Comparator<Officer>() {

			@Override
			public int compare(Officer o1, Officer o2) {
				return o1.getName().compareTo(o2.getName());
			}
		});
		sortedOfficers.addAll(officersToShipsMap.keySet());
		for (Officer officer : sortedOfficers) {
			report.append("\t" + officer.getRank() + "\t" + officer.getName() + "\t" +  officersToShipsMap.get(officer) .getName() + "\n");
		}


		report.append("\n");
		report.append("Officer ranks sorted ascendingly by popularity:\n");
		for (Map.Entry<OfficerRank, Integer>  rankCountPair: StarfleetManager.getOfficerRanksSortedByPopularity(fleet)) {
			report.append("\t" + rankCountPair.getValue() + "\t" + rankCountPair.getKey() + "\n");
		}

		report.append("\nFleet Totals:\n");
		report.append(String.format(Locale.ROOT, "\tTotal fleet crew members:\t\t\t%d\n", StarfleetManager.getTotalNumberOfFleetCrewMembers(fleet)));
		report.append(String.format(Locale.ROOT, "\tAverage age of fleet officers:\t\t\t%.2f\n", StarfleetManager.getAverageAgeOfFleetOfficers(fleet)));
		report.append(String.format(Locale.ROOT, "\tTotal annual maintenance cost:\t\t\t%d\n", StarfleetManager.getTotalMaintenanceCost(fleet)));

		return report.toString();
	}
}
