package il.ac.tau.cs.software1.starfleet.view;

import java.util.ArrayList;
import java.util.List;

import javax.swing.table.AbstractTableModel;

import il.ac.tau.cs.software1.starfleet.model.CrewMember;
import il.ac.tau.cs.software1.starfleet.model.Cylon;
import il.ac.tau.cs.software1.starfleet.model.Officer;

/*
 * The table model of the crew table: it tells the table (a JTable) what to show in every cell.
 * This class is complete, and it is an example for Question 12. DO NOT CHANGE THIS FILE.
 *
 * A JTable does not hold data. Whenever it has to draw a cell, it asks its table model:
 * how many rows are there? what is the value in row 3, column 1? AbstractTableModel is an
 * abstract class of Swing that implements most of the table model, and leaves three abstract
 * methods to its subclasses: getRowCount, getColumnCount and getValueAt.
 */
public class CrewTableModel extends AbstractTableModel {

	// The classes of Swing can be saved to files; this line only prevents a compiler warning
	private static final long serialVersionUID = 1L;

	private static final String[] COLUMN_NAMES = { "Name", "Role", "Age", "Years in Service", "Rank / Model" };
	private static final Class<?>[] COLUMN_CLASSES = { String.class, String.class, Integer.class, Integer.class, String.class };

	// The crew members that the table shows: one row for every crew member
	private List<CrewMember> crewMembers = new ArrayList<>();

	// Replaces the crew members that the table shows
	public void setCrewMembers(List<? extends CrewMember> crewMembers) {
		this.crewMembers = new ArrayList<>(crewMembers);
		// A method of AbstractTableModel: tells the table that the data changed,
		// so that it draws itself again (the table is a listener of its model)
		fireTableDataChanged();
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

	@Override
	public int getRowCount() {
		return crewMembers.size();
	}

	@Override
	public Object getValueAt(int row, int column) {
		CrewMember crewMember = crewMembers.get(row);
		switch (column) {
		case 0:
			return crewMember.getName();
		case 1:
			return crewMember.getClass().getSimpleName();
		case 2:
			return crewMember.getAge();
		case 3:
			return crewMember.getYearsInService();
		default:
			if (crewMember instanceof Officer) {
				return String.valueOf(((Officer) crewMember).getRank());
			}
			if (crewMember instanceof Cylon) {
				return "Model " + ((Cylon) crewMember).getModelNumber();
			}
			return "";
		}
	}
}
