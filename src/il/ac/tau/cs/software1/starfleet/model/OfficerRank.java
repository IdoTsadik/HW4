package il.ac.tau.cs.software1.starfleet.model;

/*
 * The ranks of the officers, from the lowest to the highest. DO NOT CHANGE THIS FILE.
 *
 * Every enum implements Comparable, and the order is the order in which the constants are
 * written: OfficerRank.Ensign.compareTo(OfficerRank.Captain) is negative.
 */
public enum OfficerRank {
	Ensign,
	Lieutenant,
	LieutenantCommander,
	Commander,
	Captain,
	Admiral;
}
