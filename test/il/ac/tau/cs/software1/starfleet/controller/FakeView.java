package il.ac.tau.cs.software1.starfleet.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import java.util.ArrayList;
import java.util.List;

import il.ac.tau.cs.software1.starfleet.model.Spaceship;
import il.ac.tau.cs.software1.starfleet.view.ShipForm;
import il.ac.tau.cs.software1.starfleet.view.StarfleetView;
import il.ac.tau.cs.software1.starfleet.view.ViewCallback;

/*
 * A view without a screen, for the tests of the controller (it has no tests of its own).
 *
 * The controller only knows the interface StarfleetView, so it cannot tell the difference
 * between the real window and this class. A FakeView remembers what it was asked to show, so
 * that a test can look at it, and it lets a test "click" like a user.
 */
class FakeView implements StarfleetView {

    // What the view shows now (null: nothing was shown yet)
    List<Spaceship> ships = null;
    String status = null;

    // All the reports and all the error messages that were shown, from the first to the last
    List<String> reports = new ArrayList<>();
    List<String> errors = new ArrayList<>();

    private ViewCallback<ShipForm> commissionCallback = null;
    private ViewCallback<Spaceship> decommissionCallback = null;
    private Runnable reportCallback = null;

    // ----------------------------------------------------------- the interface StarfleetView

    @Override
    public void showShips(List<Spaceship> ships) {
        this.ships = new ArrayList<>(ships);
    }

    @Override
    public void showStatus(String status) {
        this.status = status;
    }

    @Override
    public void showReport(String report) {
        reports.add(report);
    }

    @Override
    public void showError(String message) {
        errors.add(message);
    }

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

    // ----------------------------------------------------------- the "user" of the tests

    // The user fills the "Commission Ship" form and confirms
    void userCommissions(String shipClass, String name, int commissionYear, float maximalSpeed) {
        assertNotNull(commissionCallback, "the controller did not set the commission callback of the view");
        commissionCallback.call(new ShipForm(shipClass, name, commissionYear, maximalSpeed));
    }

    // The user asks to decommission the given ship (null: no ship is selected in the table)
    void userDecommissions(Spaceship selectedShip) {
        assertNotNull(decommissionCallback, "the controller did not set the decommission callback of the view");
        decommissionCallback.call(selectedShip);
    }

    // The user asks for the official fleet report
    void userAsksForTheReport() {
        assertNotNull(reportCallback, "the controller did not set the report callback of the view");
        reportCallback.run();
    }
}
