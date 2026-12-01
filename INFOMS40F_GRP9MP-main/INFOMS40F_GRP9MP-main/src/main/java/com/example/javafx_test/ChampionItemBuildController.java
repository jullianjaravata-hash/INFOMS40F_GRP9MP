package com.example.javafx_test;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;

import java.sql.*;
import java.util.Optional;

public class ChampionItemBuildController {
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/leaguechampreport";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    // Link table: Champion_Item_Build (champion_code, patch_number, item_code, times_built)
    private static final String ALL = "All Champions";

    private static Connection conn;

    public record BuildRow(int champCode, String champName, String patch,
                           int itemCode, String itemName, int timesBuilt) {}

    private static class Option {
        final int code;
        final String name;
        Option(int code, String name) { this.code = code; this.name = name; }
        @Override public String toString() { return name; }
    }

    @FXML private VBox buildMain, buildFormView;
    @FXML private Label recordCount, formTitle;
    @FXML private ComboBox<String> champFilter;
    @FXML private TableView<BuildRow> buildTable;
    @FXML private TableColumn<BuildRow, String> colChampion, colPatch, colItem;
    @FXML private TableColumn<BuildRow, Integer> colTimes;

    @FXML private ComboBox<Option> champBox, itemBox;
    @FXML private ComboBox<String> patchBox;
    @FXML private TextField timesField;

    private final ObservableList<BuildRow> builds = FXCollections.observableArrayList();
    private BuildRow editing;

    @FXML
    public void initialize() {
        connectDatabase();
        colChampion.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().champName()));
        colPatch.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().patch()));
        colItem.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().itemName()));
        colTimes.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().timesBuilt()));
        buildTable.setItems(builds);

        loadFilterChoices();
        champFilter.setValue(ALL);
        getBuilds();
    }

    private void connectDatabase() {
        try {
            if (conn != null && !conn.isClosed()) return;
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }

    private void loadFilterChoices() {
        champFilter.getItems().setAll(ALL);
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement("SELECT champion_name FROM Champion ORDER BY champion_name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) champFilter.getItems().add(rs.getString(1));
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
        }
    }

    @FXML
    public void getBuilds() {
        builds.clear();
        if (conn == null) {
            recordCount.setText("Not connected to the database");
            return;
        }

        String sql = "SELECT b.champion_code, c.champion_name, b.patch_number, b.item_code, i.item_name, b.times_built "
                   + "FROM Champion_Item_Build b "
                   + "JOIN Champion c ON c.champion_code = b.champion_code "
                   + "JOIN Item i ON i.item_code = b.item_code "
                   + "JOIN Patch p ON p.patch_number = b.patch_number ";
        String champ = champFilter.getValue();
        boolean filtered = champ != null && !champ.equals(ALL);
        if (filtered) sql += "WHERE c.champion_name = ? ";
        sql += "ORDER BY p.release_date DESC, c.champion_name, b.times_built DESC";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            if (filtered) ps.setString(1, champ);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    builds.add(new BuildRow(rs.getInt("champion_code"), rs.getString("champion_name"),
                            rs.getString("patch_number"), rs.getInt("item_code"),
                            rs.getString("item_name"), rs.getInt("times_built")));
                }
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
        }
        recordCount.setText(builds.size() + " Records");
    }

    @FXML public void filterBuilds() { getBuilds(); }

    @FXML
    public void addBuild() {
        editing = null;
        formTitle.setText("Add Champion Item Build");
        loadChoices();
        setKeyFieldsDisabled(false);
        champBox.setValue(null);
        patchBox.setValue(null);
        itemBox.setValue(null);
        timesField.clear();
        showForm();
    }

    @FXML
    public void updateBuild() {
        BuildRow selected = buildTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        editing = selected;
        formTitle.setText("Update Champion Item Build");
        loadChoices();
        for (Option o : champBox.getItems()) if (o.code == selected.champCode()) champBox.setValue(o);
        for (Option o : itemBox.getItems()) if (o.code == selected.itemCode()) itemBox.setValue(o);
        patchBox.setValue(selected.patch());
        timesField.setText(String.valueOf(selected.timesBuilt()));
        setKeyFieldsDisabled(true);
        showForm();
    }

    @FXML
    public void saveBuild() {
        if (conn == null) { showError("Not connected to the database."); return; }

        Option champ = champBox.getValue();
        String patch = patchBox.getValue();
        Option item = itemBox.getValue();
        if (champ == null) { showError("Please select a champion."); return; }
        if (patch == null) { showError("Please select a patch."); return; }
        if (item == null)  { showError("Please select an item."); return; }

        int times;
        String text = timesField.getText() == null ? "" : timesField.getText().trim();
        if (text.isEmpty()) { showError("Times Built is required."); return; }
        try {
            times = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            showError("Times Built must be a whole number.");
            return;
        }
        if (times < 0) { showError("Times Built cannot be negative."); return; }

        try {
            if (editing == null) {
                String sql = "INSERT INTO Champion_Item_Build (champion_code, patch_number, item_code, times_built) "
                           + "VALUES (?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, champ.code);
                    ps.setString(2, patch);
                    ps.setInt(3, item.code);
                    ps.setInt(4, times);
                    ps.executeUpdate();
                }
            } else {
                String sql = "UPDATE Champion_Item_Build SET times_built = ? "
                           + "WHERE champion_code = ? AND patch_number = ? AND item_code = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, times);
                    ps.setInt(2, editing.champCode());
                    ps.setString(3, editing.patch());
                    ps.setInt(4, editing.itemCode());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                showError("A build record for this champion, patch and item already exists. Update that record instead.");
            } else {
                showError("Database Error: " + e.getMessage());
            }
            return;
        }

        getBuilds();
        returnMainView();
    }

    @FXML
    public void deleteBuild() {
        BuildRow selected = buildTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a row in the table first.");
            return;
        }
        if (conn == null) { showError("Not connected to the database."); return; }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete the " + selected.itemName() + " build of " + selected.champName()
                        + " for patch " + selected.patch() + "?", ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        Optional<ButtonType> answer = confirm.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.YES) return;

        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM Champion_Item_Build WHERE champion_code = ? AND patch_number = ? AND item_code = ?")) {
            ps.setInt(1, selected.champCode());
            ps.setString(2, selected.patch());
            ps.setInt(3, selected.itemCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        getBuilds();
    }

    @FXML
    public void returnMainView() {
        editing = null;
        buildFormView.setVisible(false);
        buildMain.setVisible(true);
    }

    private void showForm() {
        buildMain.setVisible(false);
        buildFormView.setVisible(true);
    }

    private void setKeyFieldsDisabled(boolean disabled) {
        champBox.setDisable(disabled);
        patchBox.setDisable(disabled);
        itemBox.setDisable(disabled);
    }

    private void loadChoices() {
        champBox.getItems().clear();
        patchBox.getItems().clear();
        itemBox.getItems().clear();
        if (conn == null) return;

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT champion_code, champion_name FROM Champion ORDER BY champion_name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) champBox.getItems().add(new Option(rs.getInt(1), rs.getString(2)));
        } catch (SQLException e) { showError("Database Error: " + e.getMessage()); }

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT patch_number FROM Patch ORDER BY release_date DESC");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) patchBox.getItems().add(rs.getString(1));
        } catch (SQLException e) { showError("Database Error: " + e.getMessage()); }

        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT item_code, item_name FROM Item ORDER BY item_name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) itemBox.getItems().add(new Option(rs.getInt(1), rs.getString(2)));
        } catch (SQLException e) { showError("Database Error: " + e.getMessage()); }
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
