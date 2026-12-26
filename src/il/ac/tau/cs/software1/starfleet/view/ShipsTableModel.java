package il.ac.tau.cs.software1.starfleet.view;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import il.ac.tau.cs.software1.starfleet.model.Spaceship;

/*
 * The table model of the table of ships: it tells the table (a JTable) what to show in every
 * cell. See CrewTableModel for a complete example of a table model.
 */
public class ShipsTableModel extends AbstractTableModel {

	// The classes of Swing can be saved to files; this line only prevents a compiler warning
	private static final long serialVersionUID = 1L;

	private static final String[] COLUMN_NAMES = {
			"Name", "Class", "Commissioned", "Max. Speed", "Fire Power", "Crew", "Annual Maintenance"
	};
	private static final Class<?>[] COLUMN_CLASSES = {
			String.class, String.class, Integer.class, Float.class, Integer.class, Integer.class, Integer.class
	};

	// The ships that the table shows: one row for every ship
	private List<Spaceship> ships = new ArrayList<>();

	// Replaces the ships that the table shows
	public void setShips(List<Spaceship> ships) {
		this.ships = new ArrayList<>(ships);
		// A method of AbstractTableModel: tells the table that the data changed,
		// so that it draws itself again (the table is a listener of its model)
		fireTableDataChanged();
	}

	// Returns the ship that is shown in the given row
	public Spaceship getShipAt(int row) {
		return ships.get(row);
	}

	@Override
	public int getColumnCount() {
		return COLUMN_NAMES.length;
	}

	@Override
	public String getColumnName(int column) {
		return COLUMN_NAMES[column];
	}

	// The class of the values of a column: the table uses it to align and to sort the column
	@Override
	public Class<?> getColumnClass(int column) {
		return COLUMN_CLASSES[column];
	}

	// Returns the number of rows of the table
	@Override
	public int getRowCount() {

			return ships.size();
	}

	// Returns the value that the table shows in the given row and column. The columns are
	// described by COLUMN_NAMES, and the value of a column is of the class in COLUMN_CLASSES.
	@Override
	public Object getValueAt(int row, int column) {
		Spaceship ship = getShipAt(row);
		if (column==0) {return ship.getName();}
		if (column==1) {return ship.getClass().getSimpleName();}
		if(column==2) {return ship.getCommissionYear();}
		if (column==3) {return ship.getMaximalSpeed();}
		if (column==4){return ship.getFirePower();}
		if (column==5) {return ship.getCrewMembers().size();}
		if (column == 6) {return ship.getAnnualMaintenanceCost();}
		return null;

		
	}
}
