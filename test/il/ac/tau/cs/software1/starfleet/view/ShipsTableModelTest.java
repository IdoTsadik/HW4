package il.ac.tau.cs.software1.starfleet.view;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import il.ac.tau.cs.software1.starfleet.model.*;

/*
 * Sanity checks for Question 12 (the table model of the table of ships).
 * You are welcome to add tests of your own.
 *
 * A table model is not a window: it only answers questions about rows and columns.
 * This is why it can be tested here, without a screen.
 */
@TestMethodOrder(MethodOrderer.MethodName.class)
class ShipsTableModelTest {

    private static List<Spaceship> ships() {
        Set<CrewMember> crew = new HashSet<>();
        crew.add(new CrewWoman(28, 3, "Noa"));
        crew.add(new Officer("Tamar", 41, 15, OfficerRank.Captain));
        crew.add(new Cylon("Six", 5, 2, 6));

        List<Weapon> weapons = new ArrayList<>();
        weapons.add(new Weapon("Laser Cannons", 10, 100));
        weapons.add(new Weapon("Photon Torpedoes", 60, 450));

        List<Spaceship> ships = new ArrayList<>();
        ships.add(new TransportShip("USS Lantree", 2371, 5.5f, crew, 50, 20));
        ships.add(new Fighter("USS Carmel", 2380, 7.5f, new HashSet<CrewMember>(), weapons));
        return ships;
    }

    @Test
    void q12_emptyTableHasNoRows() {
        ShipsTableModel tableModel = new ShipsTableModel();

        assertEquals(0, tableModel.getRowCount());
        assertEquals(7, tableModel.getColumnCount());
    }

    @Test
    void q12_everyShipHasARow() {
        ShipsTableModel tableModel = new ShipsTableModel();

        tableModel.setShips(ships());

        assertEquals(2, tableModel.getRowCount());
    }

    @Test
    void q12_rowOfATransportShip() {
        ShipsTableModel tableModel = new ShipsTableModel();
        tableModel.setShips(ships());

        // The columns: "Name", "Class", "Commissioned", "Max. Speed", "Fire Power", "Crew",
        // "Annual Maintenance"
        assertEquals("USS Lantree", tableModel.getValueAt(0, 0));
        assertEquals("TransportShip", tableModel.getValueAt(0, 1));
        assertEquals(2371, tableModel.getValueAt(0, 2));
        assertEquals(5.5f, tableModel.getValueAt(0, 3));
        assertEquals(10, tableModel.getValueAt(0, 4));
        assertEquals(3, tableModel.getValueAt(0, 5));
        assertEquals(3310, tableModel.getValueAt(0, 6));
    }

    @Test
    void q12_rowOfAFighter() {
        ShipsTableModel tableModel = new ShipsTableModel();
        tableModel.setShips(ships());

        assertEquals("USS Carmel", tableModel.getValueAt(1, 0));
        assertEquals("Fighter", tableModel.getValueAt(1, 1));
        assertEquals(2380, tableModel.getValueAt(1, 2));
        assertEquals(7.5f, tableModel.getValueAt(1, 3));
        assertEquals(80, tableModel.getValueAt(1, 4));
        assertEquals(0, tableModel.getValueAt(1, 5));
        assertEquals(10550, tableModel.getValueAt(1, 6));
    }

    @Test
    void q12_valuesAreOfTheClassOfTheirColumn() {
        ShipsTableModel tableModel = new ShipsTableModel();
        tableModel.setShips(ships());

        // The table sorts a column by its class: a number that is returned as a String
        // ("2371" instead of 2371) would be sorted as text
        for (int column = 0; column < tableModel.getColumnCount(); column++) {
            Object value = tableModel.getValueAt(0, column);
            assertEquals(tableModel.getColumnClass(column), (value == null) ? null : value.getClass(),
                    "the class of the value in the column \"" + tableModel.getColumnName(column) + "\"");
        }
    }
}
