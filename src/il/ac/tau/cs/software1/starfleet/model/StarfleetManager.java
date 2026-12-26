package il.ac.tau.cs.software1.starfleet.model;


import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.ArrayList;      
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;    


public class StarfleetManager {

	/**
	 * Returns a list containing string representation of all fleet ships, sorted in descending order by
	 * fire power, and then in descending order by commission year, and finally in ascending order by
	 * name
	 */
	public static List<String> getShipDescriptionsSortedByFirePowerAndCommissionYear (Collection<Spaceship> fleet) {

		List<Spaceship> copyFleet = new ArrayList<>(fleet);
		Collections.sort(copyFleet,(a,b) -> {
			 Spaceship shipA = a;
			 Spaceship shipB = b;
			 if (shipA.getFirePower() > shipB.getFirePower()){return -1;}	 
			 if (shipB.getFirePower() > shipA.getFirePower()) {return 1;}
			 
			 if (shipA.getCommissionYear() > shipB.getCommissionYear()) {return -1;}
			 if (shipB.getCommissionYear() > shipA.getCommissionYear()) {return 1;}

			 return shipA.getName().compareTo(shipB.getName());
		});
		List<String> strList = new ArrayList<>();
		for (Spaceship ship : copyFleet)
		{
			strList.add(ship.toString());
		}
		return strList;
	}

	/**
	 * Returns a map containing ship type names as keys (the class name) and the number of instances created for each type as values
	 */
	public static Map<String, Integer> getInstanceNumberPerClass(Collection<Spaceship> fleet) {
		Map<String, Integer> counts = new HashMap<>();
		for (Spaceship ship : fleet)
		{
			String model = ship.getClass().getSimpleName();
			if (counts.containsKey(model))
			{
				counts.put(model, counts.get(model) +1);
			}
			else {
				counts.put(model, 1);
			}
		}
		return counts;

	}


	/**
	 * Returns the total annual maintenance cost of the fleet (which is the sum of maintenance costs of all the fleet's ships)
	 */
	public static int getTotalMaintenanceCost (Collection<Spaceship> fleet) {
		int total =0;
		for (Spaceship ship : fleet)
		{
			total += ship.getAnnualMaintenanceCost();
		}
		return total;

	}


	/**
	 * Returns a set containing the names of all the fleet's weapons installed on any ship
	 */
	public static Set<String> getFleetWeaponNames(Collection<Spaceship> fleet) {
		Set<String> WeaponSet = new HashSet<>();
		for (Spaceship ship : fleet)
		{
			if(!(ship instanceof myAbstractBattleShip)) {continue;}
			
			myAbstractBattleShip b = (myAbstractBattleShip)ship;
			for (Weapon w : b.getWeapon())
			{
				WeaponSet.add(w.getName());
			}
		}
			
		
		return WeaponSet;
	}

	/*
	 * Returns the total number of crew-members serving on board of the given fleet's ships.
	 * This method is given to you as an example. Do not change it.
	 */
	public static int getTotalNumberOfFleetCrewMembers(Collection<Spaceship> fleet) {
		int numberOfCrewMembers = 0;
		for (Spaceship ship : fleet) {
			numberOfCrewMembers += ship.getCrewMembers().size();
		}
		return numberOfCrewMembers;

	}

	/*
	 * Returns the average age of all officers serving on board of the given fleet's ships.
	 * This method is given to you as well, but it has a bug: see Question 10.
	 */
	public static float getAverageAgeOfFleetOfficers(Collection<Spaceship> fleet) {
		int sumOfAges = 0;  
		int numberOfOfficers = 0;
		for (Spaceship ship : fleet) {
			for (CrewMember crewMember : ship.getCrewMembers()) {
				if (crewMember instanceof Officer) {
					sumOfAges += crewMember.getAge();
					numberOfOfficers++;
				}
			}
		}
		return (float) sumOfAges / numberOfOfficers;// fixed- changed from int to float
	}

	/*
	 * Returns a map mapping the highest ranking officer on each ship (as keys), to his ship (as values).
	 * Ships that have no officers are ignored.
	 */
	public static Map<Officer, Spaceship> getHighestRankingOfficerPerShip(Collection<Spaceship> fleet) {
		Map<Officer,Spaceship> oficcerMap = new HashMap<>();
		for (Spaceship ship : fleet)
		{
			Set<? extends CrewMember> members = ship.getCrewMembers();
			Officer highestOfficer = null;
			
			for (CrewMember member : members)
			{
				if(member instanceof Officer)
				{
					Officer o = (Officer)member;
					if (highestOfficer == null || o.getRank().compareTo(highestOfficer.getRank()) > 0)
						 {
							highestOfficer = o;
						 }
				}
			}
			if (highestOfficer != null)
			{
				oficcerMap.put(highestOfficer, ship);
			}
		}
		return oficcerMap;

	}

	/*
	 * Returns a List of entries representing ranks and their occurrences.
	 * Each entry represents a pair composed of an officer rank, and the number of its occurrences among starfleet personnel.
	 * The returned list is sorted ascendingly based on the number of occurrences, and ranks with the same
	 * number of occurrences are sorted ascendingly by rank. Ranks that no officer has are not included.
	 */
	public static List<Map.Entry<OfficerRank, Integer>> getOfficerRanksSortedByPopularity(Collection<Spaceship> fleet) {

		Map<OfficerRank,Integer> rankMap = new HashMap<>();
		for (Spaceship ship : fleet)
		{
			for (CrewMember member : ship.getCrewMembers())
			{
				if (member instanceof Officer)
				{
					Officer o = (Officer) member;
					OfficerRank r = o.getRank();
					if (rankMap.containsKey(r))
					{
						rankMap.put(r, rankMap.get(r) + 1);
					}
					else { rankMap.put(r, 1);}
				}
			}
		}

		List<Map.Entry<OfficerRank, Integer>> entries = new ArrayList<>(rankMap.entrySet());
		Collections.sort(entries, (a, b) -> {

			int res = Integer.compare(a.getValue(), b.getValue());
			if (res != 0)
			{
				return res;
			}
			return a.getKey().compareTo(b.getKey());
		});


		return entries;
	}

}
