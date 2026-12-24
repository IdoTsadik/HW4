package il.ac.tau.cs.software1.starfleet;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import il.ac.tau.cs.software1.starfleet.model.*;

/*
 * The ships and the crews that Starfleet Command starts with. DO NOT CHANGE THIS FILE.
 *
 * The data is synthesized, but it is not random: every call to create() builds exactly the
 * same fleet, so the reports about it are always the same.
 */
public class SampleFleet {

	private static int crewId = 0; //used for generating unique names for crew members

	// Generates a list of spaceship objects with synthesized data
	public static List<Spaceship> create() {
		crewId = 0;
		List<Spaceship> fleet = new ArrayList<>();

		fleet.add(new TransportShip("USS Astral Queen", 2396, 5.1f, generateCrew (9,14), 2000,5000));
		fleet.add(new TransportShip("USS Lantree", 2457, 5.1f, generateCrew (4,5), 3000,10000));

		List<Weapon> weapons = new ArrayList<Weapon>();
		weapons.add(new Weapon("Laser Cannons",10,110));
		weapons.add(new Weapon("Quantum Torpedoes",120,100));
		weapons.add(new Weapon("TAU Phasers",150,280));
		fleet.add(new Fighter("USS Defiant",2423,6f, generateCrew (20,110), weapons));

		weapons = new ArrayList<Weapon>();
		weapons.add(new Weapon("Laser Cannons",10,100));
		weapons.add(new Weapon("Evaporator",30,300));
		fleet.add(new StealthCruiser("USS Galaxy",2370,9f, generateCrew (1,3), weapons));

		fleet.add(new StealthCruiser("USS Odyssey",2419,9f, generateCrew (1,3)));
		fleet.add(new StealthCruiser("USS Amsterdamer",2410,9.2f, generateCrew (1,2)));

		weapons = new ArrayList<Weapon>();
		weapons.add(new Weapon("Laser Cannons",10,110));
		weapons.add(new Weapon("Photon Torpedoes",120,260));
		fleet.add(new Bomber("USS Yamaguchi ",2416,9.9f, generateCrew (21,212), weapons,5));

		weapons = new ArrayList<Weapon>();
		weapons.add(new Weapon("Laser Cannons",10,100));
		weapons.add(new Weapon("Evaporator",30,300));
		Set<Cylon> cylons = new HashSet<>();
		cylons.add(new Cylon("Sharon", 35, 35, 5));
		fleet.add(new CylonRaider("Raider 1", 2056, 3.5f, cylons, weapons));

		weapons = new ArrayList<Weapon>();
		weapons.add(new Weapon("Laser Cannons",10,100));
		weapons.add(new Weapon("Evaporator",30,300));
		Set<CrewWoman> crewWomen = new HashSet<>();
		crewWomen.add(new Officer("Lee Adama", 28, 5, OfficerRank.Captain));
		fleet.add(new ColonialViper("Viper1", 2451,7.2f, crewWomen, weapons));

		crewWomen = new HashSet<>();
		crewWomen.add(new Officer("Cara Thrace", 28, 5, OfficerRank.Lieutenant));
		fleet.add(new ColonialViper("Viper2", 2451,7.2f, crewWomen, weapons));


		return fleet;
	}

	// Generates a set containing crew-member objects containing synthesized data
	private static Set<CrewMember> generateCrew (int numberOfOfficers, int numberOfCrewmen) {

		Set<CrewMember> crew = new HashSet<>();

		//Generating Officers
		for (int i=0; i< numberOfOfficers-1; i++) {
			crewId++;
			String name = generateName();
			Integer age = generateAge();
			Integer yearsInService = generateYearsInService();
			OfficerRank rank = generateRank();

			crew.add(new Officer(name,age,yearsInService,rank));
		}

		// Adding one captain
		crewId++;
		crew.add(new Officer(generateName(),generateAge(),generateYearsInService(),OfficerRank.Captain));

		//Generating Crewmen
		for (int i=0; i< numberOfCrewmen; i++) {
			crewId++;
			String name = generateName();
			Integer age = generateAge();
			Integer yearsInService = generateYearsInService();

			crew.add(new CrewWoman(age,yearsInService,name));
		}

		return crew;
	}

	private static String generateName() {
		final String[] nameRepository = new String[]{"Riker", "Kathryn", "Picard", "Archer", "Sisko","Troi","Crusher", "FitzRoy", "Sparrow", "Nemo", "America","Data"};
		return  nameRepository[(crewId % (nameRepository.length))] + " #" +crewId;
	}

	private static Integer generateAge() {
		final Integer[] ageRepository = new Integer[]{31, 47, 22, 21, 57, 104, 28, 19, 35, 64};
		return ageRepository[crewId % (ageRepository.length)];
	}

	private static Integer generateYearsInService() {
		final Integer[] yearsRepository =  new Integer[]{7, 2, 14, 6, 32, 16, 12, 2, 1, 17, 5};
		return yearsRepository[crewId % (yearsRepository.length)];
	}

	private static OfficerRank generateRank() {
		final OfficerRank[] ranksRepository =  new OfficerRank[]{OfficerRank.Ensign, OfficerRank.Ensign, OfficerRank.Commander, OfficerRank.Lieutenant, OfficerRank.Ensign, OfficerRank.LieutenantCommander,  OfficerRank.Lieutenant,};
		return ranksRepository[crewId % (ranksRepository.length)];
	}

}
