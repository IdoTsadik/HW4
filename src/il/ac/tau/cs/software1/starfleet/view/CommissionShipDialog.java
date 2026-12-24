package il.ac.tau.cs.software1.starfleet.view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Frame;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JSpinner;
import javax.swing.JTextField;
import javax.swing.SpinnerNumberModel;

/*
 * The "Commission Ship" form: a dialog in which the user describes a new ship.
 * DO NOT CHANGE THIS FILE.
 */
public class CommissionShipDialog extends JDialog {

	// The classes of Swing can be saved to files; this line only prevents a compiler warning
	private static final long serialVersionUID = 1L;

	private JComboBox<String> shipClassField = new JComboBox<>(ShipForm.SHIP_CLASSES);
	private JTextField nameField = new JTextField(22);
	private JSpinner commissionYearField = new JSpinner(new SpinnerNumberModel(2460, 2000, 3000, 1));
	private JSpinner maximalSpeedField = new JSpinner(new SpinnerNumberModel(5.0, 0.0, 10.0, 0.1));

	// The form that the user confirmed, or null if the user did not confirm (yet)
	private ShipForm confirmedForm = null;

	// Opens the dialog, and waits until the user closes it.
	// Returns the form that the user filled, or null if the user cancelled.
	public static ShipForm ask(Frame owner) {
		CommissionShipDialog dialog = new CommissionShipDialog(owner);
		dialog.setVisible(true);   // returns only after the dialog is closed
		return dialog.confirmedForm;
	}

	private CommissionShipDialog(Frame owner) {
		super(owner, "Commission Ship", true);
		// The year is shown as 2460 (and not as 2,460), and the speed as 5.0 (and not as 5)
		commissionYearField.setEditor(new JSpinner.NumberEditor(commissionYearField, "#"));
		maximalSpeedField.setEditor(new JSpinner.NumberEditor(maximalSpeedField, "0.0"));

		JPanel form = new JPanel(new GridBagLayout());
		form.setBorder(BorderFactory.createCompoundBorder(
				BorderFactory.createEmptyBorder(8, 8, 0, 8),
				BorderFactory.createTitledBorder("Ship Master Data")));
		addRow(form, 0, "Class:", shipClassField);
		addRow(form, 1, "Name:", nameField);
		addRow(form, 2, "Commission year:", commissionYearField);
		addRow(form, 3, "Maximal speed:", maximalSpeedField);

		JButton okButton = new JButton("OK");
		okButton.addActionListener((event) -> {
			confirmedForm = new ShipForm(
					(String) shipClassField.getSelectedItem(),
					nameField.getText().trim(),
					((Number) commissionYearField.getValue()).intValue(),
					((Number) maximalSpeedField.getValue()).floatValue());
			dispose();
		});
		JButton cancelButton = new JButton("Cancel");
		cancelButton.addActionListener((event) -> dispose());

		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttons.add(okButton);
		buttons.add(cancelButton);

		add(form, BorderLayout.CENTER);
		add(buttons, BorderLayout.SOUTH);
		getRootPane().setDefaultButton(okButton);
		// The user can start typing the name right away
		addWindowListener(new WindowAdapter() {
			@Override
			public void windowOpened(WindowEvent event) {
				nameField.requestFocusInWindow();
			}
		});
		setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
		setResizable(false);
		pack();
		setLocationRelativeTo(owner);
	}

	// Adds a row to the form: a label on the left, and the field next to it
	private static void addRow(JPanel form, int row, String label, JComponent field) {
		GridBagConstraints constraints = new GridBagConstraints();
		constraints.gridy = row;
		constraints.insets = new Insets(4, 6, 4, 6);
		constraints.anchor = GridBagConstraints.WEST;

		constraints.gridx = 0;
		form.add(new JLabel(label), constraints);

		constraints.gridx = 1;
		constraints.fill = GridBagConstraints.HORIZONTAL;
		constraints.weightx = 1.0;
		form.add(field, constraints);
	}
}
