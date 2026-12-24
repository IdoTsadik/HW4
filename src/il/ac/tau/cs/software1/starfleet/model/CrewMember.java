package il.ac.tau.cs.software1.starfleet.model;

/*
 * A crew member of any kind. DO NOT CHANGE THIS FILE.
 */
public interface CrewMember {

	// The name of the crew member. It is unique: no two crew members have the same name
	public String getName();

	// The age of the crew member, in Earth years
	public int getAge();

	// The number of years that the crew member has served in the fleet, in Earth years
	public int getYearsInService();
}
