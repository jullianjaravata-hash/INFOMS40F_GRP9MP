package com.example.javafx_test;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TabPane;

import java.time.Month;
import java.time.Year;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class ReportsController {
    @FXML private TabPane reportsTabPane;

    @FXML private ComboBox<Integer> tierYearBox, laneYearBox, itemYearBox, impactYearBox;
    @FXML private ComboBox<String> tierMonthBox, laneMonthBox, itemMonthBox, impactMonthBox;
    @FXML private ComboBox<String> itemChampBox;
    @FXML private Label tierStatusLabel, laneStatusLabel, itemStatusLabel, impactStatusLabel;

    @FXML
    public void initialize() {
        int currentYear = Year.now().getValue();
        List<Integer> years = List.of(currentYear, currentYear - 1, currentYear - 2);
        List<String> months = java.util.Arrays.stream(Month.values())
                .map(m -> m.getDisplayName(TextStyle.FULL, Locale.ENGLISH))
                .toList();

        for (ComboBox<Integer> yBox : List.of(tierYearBox, laneYearBox, itemYearBox, impactYearBox)) {
            yBox.getItems().setAll(years);
            yBox.setValue(currentYear);
        }
        for (ComboBox<String> mBox : List.of(tierMonthBox, laneMonthBox, itemMonthBox, impactMonthBox)) {
            mBox.getItems().setAll(months);
        }
    }

    public void selectReport(int tabIndex) {
        if (tabIndex >= 0 && tabIndex < reportsTabPane.getTabs().size()) {
            reportsTabPane.getSelectionModel().select(tabIndex);
        }
    }

    @FXML public void generateTierReport()        { validateAndNotify(tierYearBox, tierMonthBox, tierStatusLabel, "Champion Tier"); }
    @FXML public void generateLaneReport()        { validateAndNotify(laneYearBox, laneMonthBox, laneStatusLabel, "Lane Distribution"); }
    @FXML public void generatePatchImpactReport() { validateAndNotify(impactYearBox, impactMonthBox, impactStatusLabel, "Patch Impact"); }

    @FXML
    public void generateItemBuildReport() {
        if (!validateYearMonth(itemYearBox, itemMonthBox)) return;
        if (itemChampBox.getValue() == null) {
            showAlert("Please select a champion for the Item Build Report (populated by backend).");
            return;
        }
        itemStatusLabel.setText("Ready for backend SQL query (" + itemMonthBox.getValue() + " " + itemYearBox.getValue() + ").");
    }

    private void validateAndNotify(ComboBox<Integer> yearBox, ComboBox<String> monthBox, Label status, String name) {
        if (!validateYearMonth(yearBox, monthBox)) return;
        status.setText(name + " ready for backend SQL query (" + monthBox.getValue() + " " + yearBox.getValue() + ").");
    }

    private boolean validateYearMonth(ComboBox<Integer> yearBox, ComboBox<String> monthBox) {
        if (yearBox.getValue() == null || monthBox.getValue() == null) {
            showAlert("Please select both a Year and a Month first.");
            return false;
        }
        return true;
    }

    private void showAlert(String msg) {
        Alert alert = new Alert(Alert.AlertType.WARNING, msg);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}