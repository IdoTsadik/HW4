package il.ac.tau.cs.software1.starfleet.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Questions 2 - 3 (the spaceships).
 * These are the examples from the assignment document, and not much more: passing them does
 * not guarantee a full grade. You are welcome to add tests of your own.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class SpaceshipsTest {

    // The crew of the examples: a crew woman, an officer and a Cylon
    private static Set<CrewMember> crew() {
        Set<CrewMember> crew = new HashSet<>();
        crew.add(new CrewWoman(28, 3, "Noa"));
        crew.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        crew.add(new Cylon("Six", 5, 2, 6));
        return crew;
    }

    // A crew of two humans, for a colonial viper
    private static Set<CrewWoman> humans() {
        Set<CrewWoman> humans = new HashSet<>();
        humans.add(new CrewWoman(28, 3, "Noa"));
        humans.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        return humans;
    }

    // A crew of a single Cylon, for a Cylon raider
    private static Set<Cylon> cylons() {
        Set<Cylon> cylons = new HashSet<>();
        cylons.add(new Cylon("Six", 5, 2, 6));
        return cylons;
    }

    // The weapons of the examples: their fire power is 10 + 60, and they cost 100 + 450 a year
    private static List<Weapon> weapons() {
        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100));
        weapons.add(new Weapon("Photon Torpedoes", 60, 450));
        return weapons;
    }

    // ----------------------------------------------------------- Question 2

    @Test
    void q2_transportShip() {
        Set<CrewMember> crew = crew();
        TransportShip ship = new TransportShip("USS Lantree", 2371, 5.5f, crew, 50, 20);

        assertEquals("USS Lantree", ship.getName());
        assertEquals(2371, ship.getCommissionYear());
        assertEquals(5.5f, ship.getMaximalSpeed());
        assertEquals(crew, ship.getCrewMembers());
        assertEquals(50, ship.getCargoCapacity());
        assertEquals(20, ship.getPassengerCapacity());
        // A ship without weapons has only the built-in fire power
        assertEquals(10, ship.getFirePower());
        // 3000 + 5 * 50 + 3 * 20
        assertEquals(3310, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_fighter() {
        Set<CrewMember> crew = crew();
        List<Weapon> weapons = weapons();
        Fighter ship = new Fighter("USS Carmel", 2380, 7.5f, crew, weapons);

        assertEquals("USS Carmel", ship.getName());
        assertEquals(2380, ship.getCommissionYear());
        assertEquals(7.5f, ship.getMaximalSpeed());
        assertEquals(crew, ship.getCrewMembers());
        assertEquals(weapons, ship.getWeapon());
        // 10 + (10 + 60)
        assertEquals(80, ship.getFirePower());
        // 2500 + (100 + 450) + 1000 * 7.5
        assertEquals(10550, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_fighterEngineCostIsRoundedDown() {
        Fighter ship = new Fighter("USS Tavor", 2380, 0.4375f, crew(), weapons());

        // 2500 + (100 + 450) + 437, because 1000 * 0.4375 = 437.5
        assertEquals(3487, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_fighterEngineCostIsComputedInFloat() {
        Fighter ship = new Fighter("USS Arbel", 2380, 9.2f, crew(), weapons());

        // 2500 + (100 + 450) + 9200. The number 9.2 cannot be written exactly in binary:
        // in float arithmetic 1000 * 9.2f is exactly 9200.0, but in double arithmetic it is
        // 9199.99980926..., which is rounded down to 9199. Compute it as (int) (1000 * speed),
        // where speed is a float.
        assertEquals(12250, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_bomber() {
        Set<CrewMember> crew = crew();
        List<Weapon> weapons = weapons();
        Bomber ship = new Bomber("USS Hermon", 2365, 3.0f, crew, weapons, 3);

        assertEquals("USS Hermon", ship.getName());
        assertEquals(2365, ship.getCommissionYear());
        assertEquals(3.0f, ship.getMaximalSpeed());
        assertEquals(crew, ship.getCrewMembers());
        assertEquals(weapons, ship.getWeapon());
        assertEquals(3, ship.getNumberOfTechnicians());
        assertEquals(80, ship.getFirePower());
        // 5000 + 385: three technicians lower the 550 of the weapons by 30%
        assertEquals(5385, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_bomberWithoutTechniciansPaysTheFullCostOfItsWeapons() {
        Bomber ship = new Bomber("USS Meron", 2365, 3.0f, crew(), weapons(), 0);

        assertEquals(5550, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_stealthCruiser() {
        Set<CrewMember> crew = crew();
        List<Weapon> weapons = weapons();
        StealthCruiser ship = new StealthCruiser("USS Gilboa", 2390, 9.0f, crew, weapons);

        assertEquals("USS Gilboa", ship.getName());
        assertEquals(2390, ship.getCommissionYear());
        assertEquals(9.0f, ship.getMaximalSpeed());
        assertEquals(crew, ship.getCrewMembers());
        assertEquals(weapons, ship.getWeapon());
        assertEquals(80, ship.getFirePower());
    }

    @Test
    void q2_stealthCruiserWithTheStandardWeapons() {
        StealthCruiser ship = new StealthCruiser("USS Atzmon", 2390, 9.0f, crew());

        List<Weapon> weapons = ship.getWeapon();
        assertNotNull(weapons);
        assertEquals(1, weapons.size());
        assertEquals("Laser Cannons", weapons.get(0).getName());
        assertEquals(10, weapons.get(0).getFirePower());
        assertEquals(100, weapons.get(0).getAnnualMaintenanceCost());
        assertEquals(20, ship.getFirePower());
    }

    @Test
    void q2_stealthCruiserPaysForEveryCloakingDeviceInTheFleet() {
        // As a fighter, this ship costs 2500 + 100 + 1000 * 9.0 = 11600 a year
        StealthCruiser first = new StealthCruiser("USS Tabor", 2390, 9.0f, crew());
        int cloakingCost = first.getAnnualMaintenanceCost() - 11600;

        // Other tests create stealth cruisers too, so we do not know how many exist by now.
        // We do know that there is at least one, and that each of them adds 50.
        assertTrue(cloakingCost >= 50, "the cost of the cloaking device is at least 50");
        assertEquals(0, cloakingCost % 50, "the cost of the cloaking device is a multiple of 50");

        // One more stealth cruiser in the fleet makes every cloaking device cost 50 more
        StealthCruiser second = new StealthCruiser("USS Kineret", 2390, 9.0f, crew());

        assertEquals(11600 + cloakingCost + 50, first.getAnnualMaintenanceCost());
        assertEquals(11600 + cloakingCost + 50, second.getAnnualMaintenanceCost());
    }

    @Test
    void q2_colonialViper() {
        Set<CrewWoman> humans = humans();
        List<Weapon> weapons = weapons();
        ColonialViper ship = new ColonialViper("Viper 7", 2401, 7.2f, humans, weapons);

        assertEquals("Viper 7", ship.getName());
        assertEquals(2401, ship.getCommissionYear());
        assertEquals(7.2f, ship.getMaximalSpeed());
        assertEquals(humans, ship.getCrewMembers());
        assertEquals(weapons, ship.getWeapon());
        assertEquals(80, ship.getFirePower());
        // 4000 + (100 + 450) + 500 * 2 + 500 * 7.2 (computed in float, like the fighter)
        assertEquals(9150, ship.getAnnualMaintenanceCost());
    }

    @Test
    void q2_cylonRaider() {
        Set<Cylon> cylons = cylons();
        List<Weapon> weapons = weapons();
        CylonRaider ship = new CylonRaider("Raider 3", 2056, 3.5f, cylons, weapons);

        assertEquals("Raider 3", ship.getName());
        assertEquals(2056, ship.getCommissionYear());
        assertEquals(3.5f, ship.getMaximalSpeed());
        assertEquals(cylons, ship.getCrewMembers());
        assertEquals(weapons, ship.getWeapon());
        assertEquals(80, ship.getFirePower());
        // 3500 + (100 + 450) + 500 * 1 + 1200 * 3.5
        assertEquals(8750, ship.getAnnualMaintenanceCost());
    }

    // ----------------------------------------------------------- the design requirements

    private static final List<Class<?>> BATTLESHIPS = List.of(
            Fighter.class, Bomber.class, StealthCruiser.class, ColonialViper.class, CylonRaider.class);

    @Test
    void q2_design_everyKindOfShipIsASpaceshipAndAStealthCruiserIsAFighter() {
        // The (Object) casts let this file compile whatever the headers of your classes are
        assertTrue((Object) new TransportShip("USS Lantree", 2371, 5.5f, crew(), 50, 20) instanceof Spaceship);
        assertTrue((Object) new Fighter("USS Carmel", 2380, 7.5f, crew(), weapons()) instanceof Spaceship);
        assertTrue((Object) new Bomber("USS Hermon", 2365, 3.0f, crew(), weapons(), 3) instanceof Spaceship);
        assertTrue((Object) new StealthCruiser("USS Gilboa", 2390, 9.0f, crew()) instanceof Spaceship);
        assertTrue((Object) new ColonialViper("Viper 7", 2401, 7.2f, humans(), weapons()) instanceof Spaceship);
        assertTrue((Object) new CylonRaider("Raider 3", 2056, 3.5f, cylons(), weapons()) instanceof Spaceship);

        assertTrue((Object) new StealthCruiser("USS Gilboa", 2390, 9.0f, crew()) instanceof Fighter,
                "a StealthCruiser is a Fighter");
    }

    @Test
    void q2_design_commonMethodsAreWrittenOnlyOnce() {
        for (String method : List.of("getName", "getCommissionYear", "getMaximalSpeed", "getCrewMembers")) {
            Class<?> home = Design.classThatImplements(TransportShip.class, method);

            assertNotNull(home, method + "() is not implemented for a TransportShip");
            for (Class<?> battleship : BATTLESHIPS) {
                assertSame(home, Design.classThatImplements(battleship, method), method
                        + "() is written twice: for a TransportShip, and again for a " + battleship.getSimpleName());
            }
        }
    }

    @Test
    void q2_design_weaponsAreHandledOnlyOnce() {
        Class<?> home = Design.classThatImplements(Fighter.class, "getWeapon");

        assertNotNull(home, "getWeapon() is not implemented for a Fighter");
        for (Class<?> battleship : BATTLESHIPS) {
            assertSame(home, Design.classThatImplements(battleship, "getWeapon"),
                    "getWeapon() is written twice: for a Fighter, and again for a " + battleship.getSimpleName());
        }
        assertNull(Design.classThatImplements(TransportShip.class, "getWeapon"),
                "a TransportShip has no weapons, so it should not have a getWeapon() method");
    }

    // ----------------------------------------------------------- Question 3

    private static final String WEAPON_ARRAY_LINE =
            "\tWeaponArray=[Weapon [name=Laser Cannons, firePower=10, annualMaintenanceCost=100], "
                    + "Weapon [name=Photon Torpedoes, firePower=60, annualMaintenanceCost=450]]";

    @Test
    void q3_toStringOfATransportShip() {
        TransportShip ship = new TransportShip("USS Lantree", 2371, 5.5f, crew(), 50, 20);

        // lines() splits the string into its lines (and works for every kind of line separator)
        assertEquals(List.of(
                "TransportShip",
                "\tName=USS Lantree",
                "\tCommissionYear=2371",
                "\tMaximalSpeed=5.5",
                "\tFirePower=10",
                "\tCrewMembers=3",
                "\tAnnualMaintenanceCost=3310",
                "\tCargoCapacity=50",
                "\tPassengerCapacity=20"),
                ship.toString().lines().toList());
    }

    @Test
    void q3_toStringOfAFighter() {
        Fighter ship = new Fighter("USS Carmel", 2380, 7.5f, crew(), weapons());

        assertEquals(List.of(
                "Fighter",
                "\tName=USS Carmel",
                "\tCommissionYear=2380",
                "\tMaximalSpeed=7.5",
                "\tFirePower=80",
                "\tCrewMembers=3",
                "\tAnnualMaintenanceCost=10550",
                WEAPON_ARRAY_LINE),
                ship.toString().lines().toList());
    }

    @Test
    void q3_toStringOfABomber() {
        Bomber ship = new Bomber("USS Hermon", 2365, 3.0f, crew(), weapons(), 3);

        assertEquals(List.of(
                "Bomber",
                "\tName=USS Hermon",
                "\tCommissionYear=2365",
                "\tMaximalSpeed=3.0",
                "\tFirePower=80",
                "\tCrewMembers=3",
                "\tAnnualMaintenanceCost=5385",
                WEAPON_ARRAY_LINE,
                "\tNumberOfTechnicians=3"),
                ship.toString().lines().toList());
    }

    @Test
    void q3_toStringOfAStealthCruiser() {
        StealthCruiser ship = new StealthCruiser("USS Gilboa", 2390, 9.0f, crew());

        // The maintenance cost depends on the number of stealth cruisers that were created,
        // so the test takes it from the ship itself
        assertEquals(List.of(
                "StealthCruiser",
                "\tName=USS Gilboa",
                "\tCommissionYear=2390",
                "\tMaximalSpeed=9.0",
                "\tFirePower=20",
                "\tCrewMembers=3",
                "\tAnnualMaintenanceCost=" + ship.getAnnualMaintenanceCost(),
                "\tWeaponArray=[Weapon [name=Laser Cannons, firePower=10, annualMaintenanceCost=100]]"),
                ship.toString().lines().toList());
    }

    @Test
    void q3_toStringOfAColonialViperAndOfACylonRaider() {
        ColonialViper viper = new ColonialViper("Viper 7", 2401, 7.2f, humans(), weapons());
        CylonRaider raider = new CylonRaider("Raider 3", 2056, 3.5f, cylons(), weapons());

        assertEquals(List.of(
                "ColonialViper",
                "\tName=Viper 7",
                "\tCommissionYear=2401",
                "\tMaximalSpeed=7.2",
                "\tFirePower=80",
                "\tCrewMembers=2",
                "\tAnnualMaintenanceCost=9150",
                WEAPON_ARRAY_LINE),
                viper.toString().lines().toList());
        assertEquals(List.of(
                "CylonRaider",
                "\tName=Raider 3",
                "\tCommissionYear=2056",
                "\tMaximalSpeed=3.5",
                "\tFirePower=80",
                "\tCrewMembers=1",
                "\tAnnualMaintenanceCost=8750",
                WEAPON_ARRAY_LINE),
                raider.toString().lines().toList());
    }

    @Test
    void q3_shipsWithTheSameNameAreEqual() {
        TransportShip lantree = new TransportShip("USS Lantree", 2371, 5.5f, crew(), 50, 20);
        TransportShip sameLantree = new TransportShip("USS Lantree", 2371, 5.5f, crew(), 50, 20);
        TransportShip arava = new TransportShip("USS Arava", 2371, 5.5f, crew(), 50, 20);

        assertEquals(lantree, sameLantree);
        assertEquals(lantree.hashCode(), sameLantree.hashCode(), "equal objects have the same hash code");
        assertNotEquals(lantree, arava);
        assertNotEquals(lantree, null);
        assertNotEquals(lantree, "USS Lantree");
    }

    @Test
    void q3_aHashSetRecognizesAShipByName() {
        Set<Spaceship> fleet = new HashSet<>();
        fleet.add(new Fighter("USS Carmel", 2380, 7.5f, crew(), weapons()));
        fleet.add(new Bomber("USS Hermon", 2365, 3.0f, crew(), weapons(), 3));

        // Adding a ship that is already in the set does not change the set
        fleet.add(new Fighter("USS Carmel", 2380, 7.5f, crew(), weapons()));

        assertEquals(2, fleet.size());
        assertTrue(fleet.contains(new Bomber("USS Hermon", 2365, 3.0f, crew(), weapons(), 3)));
        assertFalse(fleet.contains(new Bomber("USS Meron", 2365, 3.0f, crew(), weapons(), 3)));
    }
}
