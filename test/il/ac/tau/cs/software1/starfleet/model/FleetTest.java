package il.ac.tau.cs.software1.starfleet.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Question 11 (the listeners of a Fleet).
 * You are welcome to add tests of your own.
 *
 * The method notifyListeners is private, so the tests cannot call it. They do what any other
 * code does: add listeners, change the fleet, and see who was called.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class FleetTest {

    private static Spaceship ship(String name) {
        return new TransportShip(name, 2371, 5.5f, new HashSet<CrewMember>(), 50, 20);
    }

    // This one passes even before Question 11: a fleet keeps its ships in order
    @Test
    void given_fleetKeepsItsShipsInTheOrderInWhichTheyWereAdded() {
        Fleet fleet = new Fleet();
        Spaceship lantree = ship("USS Lantree");
        Spaceship arava = ship("USS Arava");

        assertTrue(fleet.add(lantree));
        assertTrue(fleet.add(arava));

        assertEquals(List.of(lantree, arava), fleet.getShips());
    }

    @Test
    void q11_listenerIsCalledWhenAShipIsAdded() {
        Fleet fleet = new Fleet();
        List<String> calls = new ArrayList<>();
        fleet.addListener(() -> calls.add("called"));
        assertEquals(0, calls.size(), "adding a listener does not call it");

        fleet.add(ship("USS Lantree"));

        assertEquals(1, calls.size());
    }

    @Test
    void q11_listenerIsCalledAfterTheChange() {
        Fleet fleet = new Fleet();
        List<Integer> sizes = new ArrayList<>();
        // The listener looks at the fleet: it should already see the new ship
        fleet.addListener(() -> sizes.add(fleet.getShips().size()));

        fleet.add(ship("USS Lantree"));
        fleet.add(ship("USS Arava"));

        assertEquals(List.of(1, 2), sizes);
    }

    @Test
    void q11_listenerIsCalledWhenAShipIsRemoved() {
        Fleet fleet = new Fleet();
        Spaceship lantree = ship("USS Lantree");
        fleet.add(lantree);
        List<String> calls = new ArrayList<>();
        fleet.addListener(() -> calls.add("called"));

        assertTrue(fleet.remove(lantree));

        assertEquals(1, calls.size());
        assertEquals(0, fleet.getShips().size());
    }

    @Test
    void q11_allTheListenersAreCalledInTheOrderInWhichTheyWereAdded() {
        Fleet fleet = new Fleet();
        List<String> calls = new ArrayList<>();
        fleet.addListener(() -> calls.add("first"));
        fleet.addListener(() -> calls.add("second"));
        fleet.addListener(() -> calls.add("third"));

        fleet.add(ship("USS Lantree"));

        assertEquals(List.of("first", "second", "third"), calls);
    }

    @Test
    void q11_nothingIsNotifiedWhenTheFleetDoesNotChange() {
        Fleet fleet = new Fleet();
        Spaceship lantree = ship("USS Lantree");
        fleet.add(lantree);
        List<String> calls = new ArrayList<>();
        fleet.addListener(() -> calls.add("called"));

        // The same ship cannot be added twice, and a ship that is not in the fleet cannot be removed
        assertFalse(fleet.add(lantree));
        assertFalse(fleet.remove(ship("USS Arava")));

        assertEquals(0, calls.size());
    }

    @Test
    void q11_everyFleetHasListenersOfItsOwn() {
        Fleet first = new Fleet();
        Fleet second = new Fleet();
        List<String> calls = new ArrayList<>();
        first.addListener(() -> calls.add("first fleet"));

        second.add(ship("USS Lantree"));

        assertEquals(0, calls.size(), "the listener of one fleet was called for a change of another fleet");
    }
}
