package il.ac.tau.cs.software1.starfleet.model;

/*
 * A human crew member who is an officer: a crew woman that also has a rank.
 *
 * An officer is a crew woman, so this class already extends CrewWoman.
 * Do not change the header of this class.
 */
public class Officer extends CrewWoman {
	private OfficerRank rank;

	public Officer(String name, int age, int yearsInService, OfficerRank rank) {
		super(age, yearsInService, name);
		this.rank = rank;
	}

	// The rank of the officer
	public OfficerRank getRank() {
		return rank;
	}
}
