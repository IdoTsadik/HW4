package il.ac.tau.cs.software1.starfleet.controller;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import il.ac.tau.cs.software1.starfleet.StarfleetReport;
import il.ac.tau.cs.software1.starfleet.model.*;

/*
 * Sanity checks for Questions 13 - 14 (the controller).
 * You are welcome to add tests of your own.
 *
 * No window is opened here. The controller gets a FakeView instead of the real view, and the
 * tests play the user: they "click", and then look at the fleet and at what the view shows.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class StarfleetControllerTest {

    private Fleet fleet;
    private FakeView view;
    private Spaceship lantree, carmel;

    // JUnit calls this method before every test: a fleet of two ships, a fake view,
    // and a controller that connects them
    @BeforeEach
    void startTheProgram() {
        Set<CrewMember> lantreeCrew = new HashSet<>();
        lantreeCrew.add(new CrewWoman(28, 3, "Noa"));
        lantreeCrew.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        lantreeCrew.add(new Cylon("Six", 5, 2, 6));

        Set<CrewMember> carmelCrew = new HashSet<>();
        carmelCrew.add(new Officer("Dana", 35, 9, OfficerRank.Commander));

        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100));
        weapons.add(new Weapon("Photon Torpedoes", 60, 450));

        lantree = new TransportShip("USS Lantree", 2371, 5.5f, lantreeCrew, 50, 20);
        carmel = new Fighter("USS Carmel", 2380, 7.5f, carmelCrew, weapons);

        fleet = new Fleet();
        fleet.add(lantree);
        fleet.add(carmel);
        view = new FakeView();
        new StarfleetController(fleet, view);
    }

    // ----------------------------------------------------------- Question 13

    @Test
    void q13_viewShowsTheFleetWhenTheProgramStarts() {
        assertEquals(List.of(lantree, carmel), view.ships);
        // 3 + 1 crew members, and 3310 + 10550
        assertEquals("Ships: 2 | Crew members: 4 | Annual maintenance cost: 13860", view.status);
    }

    @Test
    void q13_viewFollowsTheFleet() {
        Spaceship arava = new TransportShip("USS Arava", 2371, 4.0f, new HashSet<CrewMember>(), 10, 0);

        // The fleet is changed directly, and not through the controller.
        // The view still follows, because the controller listens to the fleet.
        fleet.add(arava);

        assertEquals(List.of(lantree, carmel, arava), view.ships);
        assertEquals("Ships: 3 | Crew members: 4 | Annual maintenance cost: 16910", view.status);

        fleet.remove(lantree);

        assertEquals(List.of(carmel, arava), view.ships);
        assertEquals("Ships: 2 | Crew members: 1 | Annual maintenance cost: 13600", view.status);
    }

    // ----------------------------------------------------------- Question 14

    @Test
    void q14_userCommissionsAShip() {
        view.userCommissions("Bomber", "USS Hermon", 2365, 3.0f);

        List<Spaceship> ships = fleet.getShips();
        assertEquals(3, ships.size());
        Spaceship hermon = ships.get(2);
        assertTrue(hermon instanceof Bomber, "the new ship is a Bomber");
        assertEquals("USS Hermon", hermon.getName());
        assertEquals(2365, hermon.getCommissionYear());
        assertEquals(3.0f, hermon.getMaximalSpeed());
        // The view shows the new ship as well, and nothing went wrong
        assertEquals(ships, view.ships);
        assertEquals(List.of(), view.errors);
        // A new bomber has the standard equipment (see ShipFactory), so it costs 5000 + 80
        assertEquals("Ships: 3 | Crew members: 4 | Annual maintenance cost: 18940", view.status);
    }

    @Test
    void q14_twoShipsCannotHaveTheSameName() {
        // The fleet already has a ship named USS Carmel (a Fighter)
        view.userCommissions("TransportShip", "USS Carmel", 2400, 5.0f);

        assertEquals(List.of("The fleet already has a ship named USS Carmel"), view.errors);
        assertEquals(List.of(lantree, carmel), fleet.getShips());
        assertEquals(List.of(lantree, carmel), view.ships);
    }

    @Test
    void q14_aShipMustHaveAName() {
        view.userCommissions("Fighter", "", 2400, 5.0f);

        assertEquals(List.of("A ship must have a name"), view.errors);
        assertEquals(List.of(lantree, carmel), fleet.getShips());
    }

    @Test
    void q14_userDecommissionsAShip() {
        view.userDecommissions(lantree);

        assertEquals(List.of(carmel), fleet.getShips());
        assertEquals(List.of(carmel), view.ships);
        assertEquals("Ships: 1 | Crew members: 1 | Annual maintenance cost: 10550", view.status);
        assertEquals(List.of(), view.errors);
    }

    @Test
    void q14_userDecommissionsWithoutSelectingAShip() {
        view.userDecommissions(null);

        assertEquals(List.of("No ship is selected"), view.errors);
        assertEquals(List.of(lantree, carmel), fleet.getShips());
    }

    @Test
    void q14_userAsksForTheReport() {
        view.userAsksForTheReport();

        assertEquals(1, view.reports.size());
        assertNotNull(view.reports.get(0));
        assertEquals(StarfleetReport.create(fleet.getShips()), view.reports.get(0));
        assertTrue(view.reports.get(0).startsWith("*** STARFLEET COMMAND OFFICIAL REPORT ***"));
    }

    @Test
    void q14_commissionedShipCanBeDecommissioned() {
        view.userCommissions("StealthCruiser", "USS Gilboa", 2390, 9.0f);
        Spaceship gilboa = fleet.getShips().get(2);
        assertSame(gilboa, view.ships.get(2));

        view.userDecommissions(gilboa);

        assertEquals(List.of(lantree, carmel), fleet.getShips());
        assertEquals(List.of(lantree, carmel), view.ships);
    }
}
