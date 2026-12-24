package il.ac.tau.cs.software1.starfleet;

/*
 * A program that prints the official report about the sample fleet. DO NOT CHANGE THIS FILE.
 *
 * When your model is complete, the output of this program is exactly the text in the file
 * resources/starfleet/StarfleetManagerTester-Output.txt (wherever a line is indented,
 * it starts with a single tab).
 */
public class StarfleetManagerTester {

	public static void main(String[] args) {
		System.out.print(StarfleetReport.create(SampleFleet.create()));
	}
}
