package il.ac.tau.cs.software1.starfleet.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Question 10: the tests of StarfleetManager.getAverageAgeOfFleetOfficers.
 *
 * The method is given to you, and the first test below came with it. That test passes,
 * and still the method has a bug. In this file YOU write the test that catches the bug
 * (see the assignment document). We grade this file: we run it once with the method as you
 * got it, and once with a correct method.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class AverageAgeOfOfficersTest {

    // Creates a ship whose crew is the given crew members
    private static Spaceship shipWithCrew(String name, CrewMember... crewMembers) {
        Set<CrewMember> crew = new HashSet<>();
        for (CrewMember crewMember : crewMembers) {
            crew.add(crewMember);
        }
        return new TransportShip(name, 2371, 5.5f, crew, 50, 20);
    }

    // The test that came with the method
    @Test
    void q10_averageAgeOfTheOfficersOfTwoShips() {
        List<Spaceship> fleet = new ArrayList<>();
        fleet.add(shipWithCrew("USS Lantree",
                new Officer("Dana", 35, 9, OfficerRank.Commander),
                new Officer("Yael", 29, 4, OfficerRank.Lieutenant),
                new CrewWoman(60, 30, "Shir"),      // not an officer
                new Cylon("Six", 5, 2, 6)));        // not an officer
        fleet.add(shipWithCrew("USS Arava",
                new Officer("Maya", 52, 30, OfficerRank.Admiral),
                new Officer("Hila", 28, 5, OfficerRank.Lieutenant)));

        // (35 + 29 + 52 + 28) / 4
        assertEquals(36.0f, StarfleetManager.getAverageAgeOfFleetOfficers(fleet));
    }

    // TODO (Question 10): replace this test with a test of your own, which fails because of
    // the bug. Give it a name that says what it checks. You may add more than one test.
    @Test
    void q10_avgWithFraction() {
        List<Spaceship> fleet = new ArrayList<>();
        fleet.add(shipWithCrew("USS Lantree",
                new Officer("Dana", 35, 9, OfficerRank.Commander),
                new Officer("Yael", 31, 4, OfficerRank.Lieutenant),
                new CrewWoman(60, 30, "Shir"),      // not an officer
                new Cylon("Six", 5, 2, 6)));        // not an officer
        fleet.add(shipWithCrew("USS Arava",
                new Officer("Maya", 52, 30, OfficerRank.Admiral),
                new Officer("Hila", 28, 5, OfficerRank.Lieutenant)));

        // (35 + 31 + 52 + 28) / 4 = 36.5
        assertEquals(36.5f, StarfleetManager.getAverageAgeOfFleetOfficers(fleet));

    }
}
