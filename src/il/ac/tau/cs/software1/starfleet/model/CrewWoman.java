package il.ac.tau.cs.software1.starfleet.model;

/*
 * A regular, human crew member.
 *
 * As it is given to you, this class compiles and does nothing. You may change the header of
 * the class (add "extends", change "implements"), and you may delete any method below that
 * the class inherits from another class after your changes.
 */
public class CrewWoman extends myAbstractCrewMember {

	// Note the order of the parameters: the name is the last one
	public CrewWoman(int age, int yearsInService, String name){
		
		super(age, name,yearsInService);

	}

}