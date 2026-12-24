package il.ac.tau.cs.software1.starfleet.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Questions 4 - 9 (the class StarfleetManager).
 * These are the examples from the assignment document, and not much more: passing them does
 * not guarantee a full grade. You are welcome to add tests of your own.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class StarfleetManagerTest {

    // The officers of the example fleet
    private Officer tamar, dana, yael, maya, hila, roni, noga;

    // The ships of the example fleet
    private TransportShip lantree, arava;
    private Fighter carmel;
    private Bomber hermon;
    private StealthCruiser gilboa;
    private ColonialViper viper;
    private CylonRaider raider;

    private List<Spaceship> fleet;

    // JUnit calls this method before every test, so every test gets a fresh fleet
    @BeforeEach
    void createTheFleet() {
        tamar = new Officer("Tamar", 41, 15, OfficerRank.Captain);
        dana = new Officer("Dana", 35, 9, OfficerRank.Commander);
        yael = new Officer("Yael", 29, 4, OfficerRank.Lieutenant);
        maya = new Officer("Maya", 52, 30, OfficerRank.Admiral);
        hila = new Officer("Hila", 30, 5, OfficerRank.Lieutenant);
        roni = new Officer("Roni", 38, 12, OfficerRank.Commander);
        noga = new Officer("Noga", 23, 1, OfficerRank.Ensign);

        Set<CrewMember> lantreeCrew = new HashSet<>();
        lantreeCrew.add(new CrewWoman(28, 3, "Noa"));
        lantreeCrew.add(tamar);
        lantreeCrew.add(new Cylon("Six", 5, 2, 6));

        // The crew of this ship has no officers
        Set<CrewMember> aravaCrew = new HashSet<>();
        aravaCrew.add(new CrewWoman(33, 8, "Gal"));
        aravaCrew.add(new Cylon("Eight", 3, 1, 8));

        Set<CrewMember> carmelCrew = new HashSet<>();
        carmelCrew.add(dana);
        carmelCrew.add(yael);
        carmelCrew.add(new CrewWoman(24, 1, "Shir"));

        Set<CrewMember> hermonCrew = new HashSet<>();
        hermonCrew.add(maya);

        Set<CrewMember> gilboaCrew = new HashSet<>();
        gilboaCrew.add(hila);
        gilboaCrew.add(roni);

        Set<CrewWoman> viperCrew = new HashSet<>();
        viperCrew.add(noga);

        Set<Cylon> raiderCrew = new HashSet<>();
        raiderCrew.add(new Cylon("Leoben", 7, 7, 2));

        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100));
        weapons.add(new Weapon("Photon Torpedoes", 60, 450));

        List<Weapon> raiderWeapons = new ArrayList<>();
        raiderWeapons.add(new Weapon("Evaporator", 30, 300));

        lantree = new TransportShip("USS Lantree", 2371, 5.5f, lantreeCrew, 50, 20);
        arava = new TransportShip("USS Arava", 2371, 4.0f, aravaCrew, 10, 0);
        carmel = new Fighter("USS Carmel", 2380, 7.5f, carmelCrew, weapons);
        hermon = new Bomber("USS Hermon", 2365, 3.0f, hermonCrew, weapons, 3);
        // A stealth cruiser with the standard weapons (a single weapon, "Laser Cannons")
        gilboa = new StealthCruiser("USS Gilboa", 2390, 9.0f, gilboaCrew);
        viper = new ColonialViper("Viper 7", 2401, 7.2f, viperCrew, weapons);
        raider = new CylonRaider("Raider 3", 2056, 3.5f, raiderCrew, raiderWeapons);

        fleet = new ArrayList<>();
        fleet.add(lantree);
        fleet.add(arava);
        fleet.add(carmel);
        fleet.add(hermon);
        fleet.add(gilboa);
        fleet.add(viper);
        fleet.add(raider);
    }

    // ----------------------------------------------------------- Question 4

    @Test
    void q4_shipDescriptionsAreSorted() {
        List<String> descriptions = StarfleetManager.getShipDescriptionsSortedByFirePowerAndCommissionYear(fleet);

        assertNotNull(descriptions);
        // The fire powers are: Viper 7, Carmel and Hermon 80, Raider 3 40, Gilboa 20,
        // Lantree and Arava 10.
        // Viper 7 (2401) is newer than Carmel (2380), which is newer than Hermon (2365).
        // Lantree and Arava are both from 2371, and "USS Arava" comes before "USS Lantree".
        assertEquals(List.of(viper.toString(), carmel.toString(), hermon.toString(), raider.toString(),
                gilboa.toString(), arava.toString(), lantree.toString()), descriptions);
        assertFalse(carmel.toString().equals(hermon.toString()), "implement toString first (Question 3)");
    }

    // ----------------------------------------------------------- Question 5

    @Test
    void q5_instanceNumberPerClass() {
        assertEquals(Map.of("TransportShip", 2, "Fighter", 1, "Bomber", 1, "StealthCruiser", 1,
                "ColonialViper", 1, "CylonRaider", 1), StarfleetManager.getInstanceNumberPerClass(fleet));
    }

    @Test
    void q5_onlyClassesThatHaveShipsInTheFleetAreCounted() {
        assertEquals(Map.of("TransportShip", 2),
                StarfleetManager.getInstanceNumberPerClass(List.of(lantree, arava)));
    }

    // ----------------------------------------------------------- Question 6

    @Test
    void q6_totalMaintenanceCost() {
        // Lantree 3310 + Arava 3050 + Carmel 10550 + Hermon 5385 + Viper 7 8650 + Raider 3 8500
        // (Gilboa is left out: the cost of a stealth cruiser depends on the other tests)
        assertEquals(39445, StarfleetManager.getTotalMaintenanceCost(
                List.of(lantree, arava, carmel, hermon, viper, raider)));
    }

    // ----------------------------------------------------------- Question 7

    @Test
    void q7_fleetWeaponNames() {
        assertEquals(Set.of("Laser Cannons", "Photon Torpedoes", "Evaporator"),
                StarfleetManager.getFleetWeaponNames(fleet));
    }

    @Test
    void q7_aFleetWithoutBattleshipsHasNoWeapons() {
        assertEquals(Set.of(), StarfleetManager.getFleetWeaponNames(List.of(lantree, arava)));
    }

    // ----------------------------------------------------------- A method that is given to you

    @Test
    void given_totalNumberOfFleetCrewMembers() {
        // 3 + 2 + 3 + 1 + 2 + 1 + 1. This method is given, but it counts the crews of your ships.
        assertEquals(13, StarfleetManager.getTotalNumberOfFleetCrewMembers(fleet));
    }

    // ----------------------------------------------------------- Question 8

    @Test
    void q8_highestRankingOfficerPerShip() {
        Map<Officer, Spaceship> highestRanking = StarfleetManager.getHighestRankingOfficerPerShip(fleet);

        assertNotNull(highestRanking);
        // Arava and Raider 3 have no officers.
        // On Carmel and on Gilboa, a Commander outranks a Lieutenant.
        assertEquals(5, highestRanking.size());
        assertSame(lantree, highestRanking.get(tamar));
        assertSame(carmel, highestRanking.get(dana));
        assertSame(hermon, highestRanking.get(maya));
        assertSame(gilboa, highestRanking.get(roni));
        assertSame(viper, highestRanking.get(noga));
    }

    @Test
    void q8_theMapFindsAnOfficerByName() {
        Map<Officer, Spaceship> highestRanking = StarfleetManager.getHighestRankingOfficerPerShip(fleet);

        assertNotNull(highestRanking);
        // This is another object that is equal to tamar. A HashMap finds it only if Officer
        // has the methods equals and hashCode (Question 1).
        Officer sameTamar = new Officer("Tamar", 41, 15, OfficerRank.Captain);
        assertSame(lantree, highestRanking.get(sameTamar));
    }

    // ----------------------------------------------------------- Question 9

    @Test
    void q9_officerRanksSortedByPopularity() {
        List<Map.Entry<OfficerRank, Integer>> ranks = StarfleetManager.getOfficerRanksSortedByPopularity(fleet);

        assertNotNull(ranks);
        // One Ensign, one Captain and one Admiral, and then two Lieutenants and two Commanders.
        // Among ranks with the same number of officers, the lower rank comes first.
        assertEquals(5, ranks.size());
        assertEquals(OfficerRank.Ensign, ranks.get(0).getKey());
        assertEquals(1, ranks.get(0).getValue());
        assertEquals(OfficerRank.Captain, ranks.get(1).getKey());
        assertEquals(1, ranks.get(1).getValue());
        assertEquals(OfficerRank.Admiral, ranks.get(2).getKey());
        assertEquals(1, ranks.get(2).getValue());
        assertEquals(OfficerRank.Lieutenant, ranks.get(3).getKey());
        assertEquals(2, ranks.get(3).getValue());
        assertEquals(OfficerRank.Commander, ranks.get(4).getKey());
        assertEquals(2, ranks.get(4).getValue());
    }
}
