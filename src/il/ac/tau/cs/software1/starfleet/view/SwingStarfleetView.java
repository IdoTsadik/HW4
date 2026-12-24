package il.ac.tau.cs.software1.starfleet.view;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JDialog;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JMenuItem;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTabbedPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JToolBar;
import javax.swing.JTree;
import javax.swing.KeyStroke;
import javax.swing.ListSelectionModel;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import javax.swing.border.BevelBorder;
import javax.swing.tree.DefaultMutableTreeNode;
import javax.swing.tree.TreePath;

import il.ac.tau.cs.software1.starfleet.model.CrewMember;
import il.ac.tau.cs.software1.starfleet.model.Spaceship;

/*
 * The real view of Starfleet Command: a window, built with the Swing library of Java.
 * DO NOT CHANGE THIS FILE.
 *
 * You do not have to understand all the details here. Notice two things:
 *   1. The view never changes the fleet, and never computes anything about it. It shows what
 *      it is asked to show (the "show" methods), and when the user asks for something, it
 *      calls a callback and lets somebody else decide what to do.
 *   2. Every button and every menu item gets a listener, which is a lambda expression:
 *      Swing uses the Observer design pattern all over.
 */
public class SwingStarfleetView extends JFrame implements StarfleetView {

	// The classes of Swing can be saved to files; this line only prevents a compiler warning
	private static final long serialVersionUID = 1L;

	private static final String APPLICATION_NAME = "Starfleet Command";

	// The table of ships, and its table model (see Question 12)
	private ShipsTableModel shipsTableModel = new ShipsTableModel();
	private JTable shipsTable = new JTable(shipsTableModel);

	// The details of the ship that is selected in the table of ships
	private JTextArea descriptionArea = new JTextArea();
	private CrewTableModel crewTableModel = new CrewTableModel();
	private JTable crewTable = new JTable(crewTableModel);

	private JLabel statusLabel = new JLabel(" ");

	// The callbacks. They are null until somebody sets them (see Question 14).
	private ViewCallback<ShipForm> commissionCallback = null;
	private ViewCallback<Spaceship> decommissionCallback = null;
	private Runnable reportCallback = null;

	// Makes all the windows of the program look the same on every computer:
	// the classic look of Java programs (its name is "Metal"), title bars included
	public static void useTheClassicJavaLook() {
		try {
			UIManager.setLookAndFeel(UIManager.getCrossPlatformLookAndFeelClassName());
			JFrame.setDefaultLookAndFeelDecorated(true);
			JDialog.setDefaultLookAndFeelDecorated(true);
		} catch (Exception e) {
			// Not a problem: the program will have the look of the operating system
		}
	}

	public SwingStarfleetView() {
		super(APPLICATION_NAME + " - Fleet Management System");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

		setJMenuBar(createMenuBar());
		add(createToolBar(), BorderLayout.NORTH);
		add(createMainArea(), BorderLayout.CENTER);
		add(createStatusBar(), BorderLayout.SOUTH);

		setSize(1060, 720);
		setLocationRelativeTo(null);
	}

	// ------------------------------------------------------------ what the view shows

	@Override
	public void showShips(List<Spaceship> ships) {
		// The selected ship stays selected, if it is still in the table
		Spaceship selectedShip = getSelectedShip();
		shipsTableModel.setShips(ships);
		int row = (selectedShip == null) ? -1 : ships.indexOf(selectedShip);
		if (row >= 0 && row < shipsTable.getRowCount()) {
			int rowOnScreen = shipsTable.convertRowIndexToView(row);
			shipsTable.setRowSelectionInterval(rowOnScreen, rowOnScreen);
		}
		showDetailsOfTheSelectedShip();
	}

	@Override
	public void showStatus(String status) {
		statusLabel.setText(" " + status);
	}

	@Override
	public void showReport(String report) {
		JTextArea text = new JTextArea(report, 32, 100);
		text.setEditable(false);
		text.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		text.setTabSize(4);
		text.setCaretPosition(0);

		JDialog dialog = new JDialog(this, "Official Fleet Report", false);
		JButton closeButton = new JButton("Close");
		closeButton.addActionListener((event) -> dialog.dispose());
		JPanel buttons = new JPanel(new FlowLayout(FlowLayout.RIGHT));
		buttons.add(closeButton);

		dialog.add(new JScrollPane(text), BorderLayout.CENTER);
		dialog.add(buttons, BorderLayout.SOUTH);
		dialog.pack();
		dialog.setLocationRelativeTo(this);
		dialog.setVisible(true);
	}

	@Override
	public void showError(String message) {
		JOptionPane.showMessageDialog(this, message, APPLICATION_NAME, JOptionPane.ERROR_MESSAGE);
	}

	// ------------------------------------------------------------ what the user asks for

	@Override
	public void setCommissionCallback(ViewCallback<ShipForm> callback) {
		commissionCallback = callback;
	}

	@Override
	public void setDecommissionCallback(ViewCallback<Spaceship> callback) {
		decommissionCallback = callback;
	}

	@Override
	public void setReportCallback(Runnable callback) {
		reportCallback = callback;
	}

	// The three methods below run when the user chooses an action, in the menu or in the
	// toolbar. None of them does the action itself: they call the callbacks.

	private void commissionShipWasChosen() {
		if (commissionCallback == null) {
			showNothingHappens("Commission Ship");
			return;
		}
		ShipForm form = CommissionShipDialog.ask(this);
		if (form != null) {
			commissionCallback.call(form);
		}
	}

	private void decommissionShipWasChosen() {
		if (decommissionCallback == null) {
			showNothingHappens("Decommission Ship");
			return;
		}
		Spaceship selectedShip = getSelectedShip();
		if (selectedShip != null) {
			int answer = JOptionPane.showConfirmDialog(this,
					"Decommission the ship " + selectedShip.getName() + "?",
					APPLICATION_NAME, JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
			if (answer != JOptionPane.YES_OPTION) {
				return;
			}
		}
		decommissionCallback.call(selectedShip);
	}

	private void fleetReportWasChosen() {
		if (reportCallback == null) {
			showNothingHappens("Official Fleet Report");
			return;
		}
		reportCallback.run();
	}

	private void showNothingHappens(String action) {
		JOptionPane.showMessageDialog(this,
				"Nothing happens yet: nobody set a callback for \"" + action + "\".\n"
						+ "This is the job of the controller (see Question 14).",
				APPLICATION_NAME, JOptionPane.INFORMATION_MESSAGE);
	}

	// ------------------------------------------------------------ the selected ship

	// Returns the ship that is selected in the table of ships, or null if no ship is selected
	private Spaceship getSelectedShip() {
		int rowOnScreen = shipsTable.getSelectedRow();
		if (rowOnScreen < 0 || rowOnScreen >= shipsTable.getRowCount()) {
			return null;
		}
		// The user may sort the table, so the rows on the screen are not in the order of the model
		return shipsTableModel.getShipAt(shipsTable.convertRowIndexToModel(rowOnScreen));
	}

	private void showDetailsOfTheSelectedShip() {
		Spaceship ship = getSelectedShip();
		List<CrewMember> crewMembers = new ArrayList<>();
		if (ship != null && ship.getCrewMembers() != null) {
			crewMembers.addAll(ship.getCrewMembers());
			Collections.sort(crewMembers, new Comparator<CrewMember>() {
				@Override
				public int compare(CrewMember a, CrewMember b) {
					return String.valueOf(a.getName()).compareTo(String.valueOf(b.getName()));
				}
			});
		}
		descriptionArea.setText((ship == null) ? "" : ship.toString());
		descriptionArea.setCaretPosition(0);
		crewTableModel.setCrewMembers(crewMembers);
	}

	// ------------------------------------------------------------ building the window

	private JMenuBar createMenuBar() {
		JMenu fileMenu = new JMenu("File");
		fileMenu.setMnemonic(KeyEvent.VK_F);
		JMenuItem exitItem = new JMenuItem("Exit", KeyEvent.VK_X);
		exitItem.addActionListener((event) -> dispose());
		fileMenu.add(exitItem);

		JMenu fleetMenu = new JMenu("Fleet");
		fleetMenu.setMnemonic(KeyEvent.VK_L);
		JMenuItem commissionItem = new JMenuItem("Commission Ship...", KeyEvent.VK_C);
		commissionItem.setAccelerator(KeyStroke.getKeyStroke("control N"));
		commissionItem.addActionListener((event) -> commissionShipWasChosen());
		JMenuItem decommissionItem = new JMenuItem("Decommission Ship", KeyEvent.VK_D);
		decommissionItem.setAccelerator(KeyStroke.getKeyStroke("DELETE"));
		decommissionItem.addActionListener((event) -> decommissionShipWasChosen());
		fleetMenu.add(commissionItem);
		fleetMenu.add(decommissionItem);

		JMenu reportsMenu = new JMenu("Reports");
		reportsMenu.setMnemonic(KeyEvent.VK_R);
		JMenuItem reportItem = new JMenuItem("Official Fleet Report", KeyEvent.VK_O);
		reportItem.setAccelerator(KeyStroke.getKeyStroke("control R"));
		reportItem.addActionListener((event) -> fleetReportWasChosen());
		reportsMenu.add(reportItem);

		JMenu helpMenu = new JMenu("Help");
		helpMenu.setMnemonic(KeyEvent.VK_H);
		JMenuItem aboutItem = new JMenuItem("About " + APPLICATION_NAME + "...", KeyEvent.VK_A);
		aboutItem.addActionListener((event) -> JOptionPane.showMessageDialog(this,
				APPLICATION_NAME + " - Fleet Management System\n"
						+ "Intro to Software Engineering, Tel Aviv University, 2027a",
				"About " + APPLICATION_NAME, JOptionPane.INFORMATION_MESSAGE));
		helpMenu.add(aboutItem);

		JMenuBar menuBar = new JMenuBar();
		menuBar.add(fileMenu);
		menuBar.add(fleetMenu);
		menuBar.add(reportsMenu);
		menuBar.add(helpMenu);
		return menuBar;
	}

	private JToolBar createToolBar() {
		JButton commissionButton = new JButton("Commission Ship...", UIManager.getIcon("FileView.fileIcon"));
		commissionButton.addActionListener((event) -> commissionShipWasChosen());
		JButton decommissionButton = new JButton("Decommission Ship", UIManager.getIcon("FileChooser.upFolderIcon"));
		decommissionButton.addActionListener((event) -> decommissionShipWasChosen());
		JButton reportButton = new JButton("Official Fleet Report", UIManager.getIcon("FileChooser.detailsViewIcon"));
		reportButton.addActionListener((event) -> fleetReportWasChosen());

		JToolBar toolBar = new JToolBar();
		toolBar.setFloatable(false);
		toolBar.add(commissionButton);
		toolBar.add(decommissionButton);
		toolBar.addSeparator();
		toolBar.add(reportButton);
		return toolBar;
	}

	private JComponent createMainArea() {
		JSplitPane mainArea = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, createNavigator(), createFleetArea());
		mainArea.setDividerLocation(200);
		return mainArea;
	}

	// The tree on the left side of the window
	private JComponent createNavigator() {
		DefaultMutableTreeNode root = new DefaultMutableTreeNode(APPLICATION_NAME);
		DefaultMutableTreeNode fleetNode = new DefaultMutableTreeNode("Fleet");
		DefaultMutableTreeNode shipsNode = new DefaultMutableTreeNode("Spaceships");
		DefaultMutableTreeNode reportsNode = new DefaultMutableTreeNode("Reports");
		DefaultMutableTreeNode reportNode = new DefaultMutableTreeNode("Official Fleet Report");
		root.add(fleetNode);
		fleetNode.add(shipsNode);
		root.add(reportsNode);
		reportsNode.add(reportNode);

		JTree tree = new JTree(root);
		for (int row = 0; row < tree.getRowCount(); row++) {
			tree.expandRow(row);
		}
		TreePath shipsPath = new TreePath(shipsNode.getPath());
		tree.setSelectionPath(shipsPath);
		tree.addTreeSelectionListener((event) -> {
			if (event.getPath().getLastPathComponent() == reportNode && event.isAddedPath()) {
				// Go back to the ships, and only then show the report
				SwingUtilities.invokeLater(() -> {
					tree.setSelectionPath(shipsPath);
					fleetReportWasChosen();
				});
			}
		});

		JScrollPane navigator = new JScrollPane(tree);
		navigator.setBorder(BorderFactory.createTitledBorder("Modules"));
		navigator.setMinimumSize(new Dimension(120, 100));
		return navigator;
	}

	// The table of ships, and under it the details of the selected ship
	private JComponent createFleetArea() {
		shipsTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
		shipsTable.setAutoCreateRowSorter(true);   // a click on a column header sorts the table
		shipsTable.setFillsViewportHeight(true);
		shipsTable.setGridColor(Color.LIGHT_GRAY);
		shipsTable.setRowHeight(20);
		shipsTable.getColumnModel().getColumn(0).setPreferredWidth(170);
		shipsTable.getColumnModel().getColumn(6).setPreferredWidth(130);
		shipsTable.getSelectionModel().addListSelectionListener((event) -> showDetailsOfTheSelectedShip());
		JScrollPane ships = new JScrollPane(shipsTable);
		ships.setBorder(BorderFactory.createTitledBorder("Spaceships"));

		descriptionArea.setEditable(false);
		descriptionArea.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 12));
		descriptionArea.setTabSize(4);
		crewTable.setAutoCreateRowSorter(true);
		crewTable.setFillsViewportHeight(true);
		crewTable.setGridColor(Color.LIGHT_GRAY);
		crewTable.setRowHeight(20);
		JTabbedPane details = new JTabbedPane();
		details.addTab("Description", new JScrollPane(descriptionArea));
		details.addTab("Crew", new JScrollPane(crewTable));
		details.setBorder(BorderFactory.createTitledBorder("Selected Ship"));

		JSplitPane fleetArea = new JSplitPane(JSplitPane.VERTICAL_SPLIT, ships, details);
		fleetArea.setDividerLocation(300);
		fleetArea.setResizeWeight(0.5);
		return fleetArea;
	}

	private JComponent createStatusBar() {
		JLabel versionLabel = new JLabel(APPLICATION_NAME + " 8.0  ");
		JPanel statusBar = new JPanel(new BorderLayout());
		statusBar.setBorder(BorderFactory.createBevelBorder(BevelBorder.LOWERED));
		statusBar.add(statusLabel, BorderLayout.CENTER);
		statusBar.add(versionLabel, BorderLayout.EAST);
		return statusBar;
	}
}
