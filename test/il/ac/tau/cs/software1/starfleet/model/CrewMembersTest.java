package il.ac.tau.cs.software1.starfleet.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

/*
 * Sanity checks for Question 1 (the crew members).
 * These are the examples from the assignment document, and not much more: passing them does
 * not guarantee a full grade. You are welcome to add tests of your own.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class CrewMembersTest {

    @Test
    void q1_crewWoman() {
        // Note the order of the arguments: age, years in service, name
        CrewWoman noa = new CrewWoman(28, 3, "Noa");

        assertEquals("Noa", noa.getName());
        assertEquals(28, noa.getAge());
        assertEquals(3, noa.getYearsInService());
    }

    @Test
    void q1_officer() {
        Officer tamar = new Officer("Tamar", 41, 15, OfficerRank.Captain);

        assertEquals("Tamar", tamar.getName());
        assertEquals(41, tamar.getAge());
        assertEquals(15, tamar.getYearsInService());
        assertEquals(OfficerRank.Captain, tamar.getRank());
    }

    @Test
    void q1_cylon() {
        Cylon six = new Cylon("Six", 5, 2, 6);

        assertEquals("Six", six.getName());
        assertEquals(5, six.getAge());
        assertEquals(2, six.getYearsInService());
        assertEquals(6, six.getModelNumber());
    }

    // ----------------------------------------------------------- the design requirements

    @Test
    void q1_design_everyoneIsACrewMemberButACylonIsNotACrewWoman() {
        // The (Object) casts let this file compile whatever the headers of your classes are
        assertTrue((Object) new CrewWoman(28, 3, "Noa") instanceof CrewMember);
        assertTrue((Object) new Officer("Tamar", 41, 15, OfficerRank.Captain) instanceof CrewMember);
        assertTrue((Object) new Cylon("Six", 5, 2, 6) instanceof CrewMember);

        assertTrue((Object) new Officer("Tamar", 41, 15, OfficerRank.Captain) instanceof CrewWoman,
                "an Officer is a CrewWoman");
        assertFalse((Object) new Cylon("Six", 5, 2, 6) instanceof CrewWoman,
                "a Cylon is not a CrewWoman");
    }

    @Test
    void q1_design_commonMethodsAreWrittenOnlyOnce() {
        for (String method : List.of("getName", "getAge", "getYearsInService")) {
            Class<?> home = Design.classThatImplements(CrewWoman.class, method);

            assertNotNull(home, method + "() is not implemented for a CrewWoman");
            assertSame(home, Design.classThatImplements(Cylon.class, method),
                    method + "() is written twice: for a CrewWoman, and again for a Cylon");
            assertSame(home, Design.classThatImplements(Officer.class, method),
                    method + "() is written twice: for a CrewWoman, and again for an Officer");
        }
    }

    // ----------------------------------------------------------- equals and hashCode

    @Test
    void q1_crewMembersWithTheSameNameAreEqual() {
        CrewWoman noa = new CrewWoman(28, 3, "Noa");
        CrewWoman sameNoa = new CrewWoman(28, 3, "Noa");
        CrewWoman shir = new CrewWoman(28, 3, "Shir");

        assertEquals(noa, sameNoa);
        assertEquals(noa.hashCode(), sameNoa.hashCode(), "equal objects have the same hash code");
        assertNotEquals(noa, shir);
        assertNotEquals(noa, null);
        assertNotEquals(noa, "Noa");
    }

    @Test
    void q1_officersAndCylonsAreComparedByNameToo() {
        assertEquals(new Officer("Tamar", 41, 15, OfficerRank.Captain),
                new Officer("Tamar", 41, 15, OfficerRank.Captain));
        assertNotEquals(new Officer("Tamar", 41, 15, OfficerRank.Captain),
                new Officer("Dana", 41, 15, OfficerRank.Captain));
        assertEquals(new Cylon("Six", 5, 2, 6), new Cylon("Six", 5, 2, 6));
        assertNotEquals(new Cylon("Six", 5, 2, 6), new Cylon("Eight", 5, 2, 6));
    }

    @Test
    void q1_aHashSetRecognizesACrewMemberByName() {
        Set<CrewMember> crew = new HashSet<>();
        crew.add(new CrewWoman(28, 3, "Noa"));
        crew.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        crew.add(new Cylon("Six", 5, 2, 6));

        // Adding a crew member that is already in the set does not change the set
        crew.add(new CrewWoman(28, 3, "Noa"));

        assertEquals(3, crew.size());
        assertTrue(crew.contains(new Officer("Tamar", 41, 15, OfficerRank.Captain)));
        assertTrue(crew.contains(new Cylon("Six", 5, 2, 6)));
        assertFalse(crew.contains(new CrewWoman(24, 1, "Shir")));
    }
}
