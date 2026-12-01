package com.example.javafx_test;

import javafx.beans.property.ReadOnlyObjectWrapper;
import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;

import java.sql.*;
import java.time.LocalDate;
import java.time.Month;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

public class PatchesController {
    private static Connection conn;

    private static final String ALL = "All";
    private static final List<String> CHANGE_TYPES = List.of("Buff", "Nerf", "Adjustment");

    public record PatchRow(String number, String releaseDate, int totalGames, int changeCount, String summary) {}
    public record ChangeRow(int changeCode, int champCode, String champName, String type, String desc) {}
    public record ChampOption(int code, String name) {
        @Override public String toString() { return name; }
    }

    @FXML private VBox patchesMain, patchFormView, patchDetailsView, changeFormView;

    @FXML private Label patchCountLabel, patchFooterLabel;
    @FXML private ComboBox<String> patchYearFilter, patchMonthFilter;
    @FXML private TableView<PatchRow> patchTable;
    @FXML private TableColumn<PatchRow, String> colPatchNumber, colReleaseDate, colPatchSummary;
    @FXML private TableColumn<PatchRow, Integer> colGamesAnalyzed, colChangeCount;

    @FXML private Label patchFormTitle;
    @FXML private TextField patchNumberField, patchGamesField;
    @FXML private DatePicker patchReleaseDatePicker;
    @FXML private TextArea patchSummaryArea;

    @FXML private Label detailTitleLabel, detailSubtitleLabel, detailSummaryLabel, detailFooterLabel;
    @FXML private VBox detailChangesBox;

    @FXML private Label changeFormTitle;
    @FXML private TextField changePatchField;
    @FXML private ComboBox<ChampOption> changeChampBox;
    @FXML private ComboBox<String> changeTypeBox;
    @FXML private TextArea changeDescArea;

    private final ObservableList<PatchRow> patches = FXCollections.observableArrayList();
    private PatchRow editingPatch;
    private PatchRow currentPatch;
    private ChangeRow selectedChange;
    private ChangeRow editingChange;
    private HBox selectedChangeCard;

    @FXML
    public void initialize() {
        connectDatabase();
        setupPatchTable();
        setupFilters();
        changeTypeBox.getItems().setAll(CHANGE_TYPES);
        loadPatches();
    }

    private void connectDatabase() {
        String url = "jdbc:mysql://localhost:3306/leaguechampreport";
        String user = "root";
        String password = "NissanSkylineR34";
        try {
            if (conn != null && !conn.isClosed()) return;
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }

    private void setupPatchTable() {
        colPatchNumber.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().number()));
        colReleaseDate.setCellValueFactory(c -> new ReadOnlyStringWrapper(
                c.getValue().releaseDate() == null ? "—" : c.getValue().releaseDate()));
        colGamesAnalyzed.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().totalGames()));
        colGamesAnalyzed.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Integer val, boolean empty) {
                super.updateItem(val, empty);
                setText(empty || val == null ? null : String.format("%,d", val));
            }
        });
        colChangeCount.setCellValueFactory(c -> new ReadOnlyObjectWrapper<>(c.getValue().changeCount()));
        colPatchSummary.setCellValueFactory(c -> new ReadOnlyStringWrapper(
                c.getValue().summary() == null ? "" : c.getValue().summary()));
        patchTable.setItems(patches);

        patchTable.setRowFactory(tv -> {
            TableRow<PatchRow> row = new TableRow<>();
            row.setOnMouseClicked(e -> {
                if (e.getClickCount() == 2 && !row.isEmpty()) {
                    openPatchDetails(row.getItem());
                }
            });
            return row;
        });
        patchTable.setOnKeyPressed(e -> {
            if (e.getCode() == KeyCode.ENTER) {
                PatchRow sel = patchTable.getSelectionModel().getSelectedItem();
                if (sel != null) openPatchDetails(sel);
            }
        });
    }

    private void setupFilters() {
        patchMonthFilter.getItems().add(ALL);
        Arrays.stream(Month.values()).forEach(m ->
                patchMonthFilter.getItems().add(m.getDisplayName(TextStyle.FULL, Locale.ENGLISH)));
        patchMonthFilter.setValue(ALL);
        loadYearChoices();
    }

    private void loadYearChoices() {
        String previous = patchYearFilter.getValue();
        patchYearFilter.getItems().setAll(ALL);
        if (conn != null) {
            String sql = "SELECT DISTINCT YEAR(release_date) AS yr FROM Patch "
                       + "WHERE release_date IS NOT NULL ORDER BY yr DESC";
            try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    patchYearFilter.getItems().add(String.valueOf(rs.getInt("yr")));
                }
            } catch (SQLException e) {
                showError("Database Error: " + e.getMessage());
            }
        }
        patchYearFilter.setValue(previous != null && patchYearFilter.getItems().contains(previous) ? previous : ALL);
    }

    @FXML
    public void loadPatches() {
        patches.clear();
        if (conn == null) {
            patchCountLabel.setText("Not connected to the database");
            patchFooterLabel.setText("Connect MySQL to view patches.");
            return;
        }

        String y = patchYearFilter.getValue();
        String m = patchMonthFilter.getValue();
        boolean hasYear = y != null && !y.equals(ALL);
        boolean hasMonth = m != null && !m.equals(ALL);

        StringBuilder sql = new StringBuilder(
                "SELECT p.patch_number, p.release_date, COALESCE(p.total_games_analyzed, 0) AS games, "
              + "COUNT(pc.change_code) AS change_cnt, p.patch_notes_summary "
              + "FROM Patch p LEFT JOIN Patch_Change pc ON pc.patch_number = p.patch_number ");

        List<Integer> params = new ArrayList<>();
        if (hasYear || hasMonth) {
            sql.append("WHERE 1=1 ");
            if (hasYear) {
                sql.append("AND YEAR(p.release_date) = ? ");
                params.add(Integer.parseInt(y));
            }
            if (hasMonth) {
                sql.append("AND MONTH(p.release_date) = ? ");
                params.add(Month.valueOf(m.toUpperCase(Locale.ENGLISH)).getValue());
            }
        }
        sql.append("GROUP BY p.patch_number, p.release_date, p.total_games_analyzed, p.patch_notes_summary "
                 + "ORDER BY p.release_date DESC, p.patch_number DESC");

        try (PreparedStatement ps = conn.prepareStatement(sql.toString())) {
            for (int i = 0; i < params.size(); i++) ps.setInt(i + 1, params.get(i));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    patches.add(new PatchRow(
                            rs.getString("patch_number"),
                            rs.getString("release_date"),
                            rs.getInt("games"),
                            rs.getInt("change_cnt"),
                            rs.getString("patch_notes_summary")));
                }
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
        }

        int total = queryTotalPatches();
        patchCountLabel.setText(patches.size() + (patches.size() == 1 ? " record" : " records"));
        patchFooterLabel.setText("Showing " + patches.size() + " of " + total + " records.");
    }

    private int queryTotalPatches() {
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM Patch");
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? rs.getInt(1) : patches.size();
        } catch (SQLException e) {
            return patches.size();
        }
    }

    @FXML public void filterPatches() { loadPatches(); }

    @FXML
    public void addPatch() {
        editingPatch = null;
        patchFormTitle.setText("Add New Patch");
        patchNumberField.setDisable(false);
        patchNumberField.clear();
        patchReleaseDatePicker.setValue(LocalDate.now());
        patchGamesField.clear();
        patchSummaryArea.clear();
        showOnly(patchFormView);
    }

    @FXML
    public void updatePatch() {
        PatchRow selected = patchTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a patch row in the table first.");
            return;
        }
        editingPatch = selected;
        patchFormTitle.setText("Update Patch " + selected.number());
        patchNumberField.setText(selected.number());
        patchNumberField.setDisable(true);
        patchReleaseDatePicker.setValue(selected.releaseDate() != null && !selected.releaseDate().isBlank()
                ? LocalDate.parse(selected.releaseDate()) : null);
        patchGamesField.setText(String.valueOf(selected.totalGames()));
        patchSummaryArea.setText(selected.summary() == null ? "" : selected.summary());
        showOnly(patchFormView);
    }

    @FXML
    public void savePatch() {
        if (conn == null) { showError("Not connected to the database."); return; }

        String number = patchNumberField.getText() == null ? "" : patchNumberField.getText().trim();
        LocalDate date = patchReleaseDatePicker.getValue();
        String summary = patchSummaryArea.getText() == null ? "" : patchSummaryArea.getText().trim();

        if (number.isEmpty())       { showError("Patch number is required."); return; }
        if (number.length() > 10)   { showError("Patch number must be 10 characters or fewer."); return; }
        if (date == null)           { showError("Release date is required."); return; }

        int games;
        try {
            games = parseNonNegativeInt(patchGamesField, "Total Games Analyzed");
        } catch (IllegalArgumentException e) {
            showError(e.getMessage());
            return;
        }

        try {
            if (editingPatch == null) {
                String sql = "INSERT INTO Patch (patch_number, release_date, total_games_analyzed, patch_notes_summary) "
                           + "VALUES (?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, number);
                    ps.setDate(2, Date.valueOf(date));
                    ps.setInt(3, games);
                    ps.setString(4, summary);
                    ps.executeUpdate();
                }
            } else {
                String sql = "UPDATE Patch SET release_date = ?, total_games_analyzed = ?, patch_notes_summary = ? "
                           + "WHERE patch_number = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setDate(1, Date.valueOf(date));
                    ps.setInt(2, games);
                    ps.setString(3, summary);
                    ps.setString(4, editingPatch.number());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            if (e.getErrorCode() == 1062) {
                showError("Patch " + number + " already exists.");
            } else {
                showError("Database Error: " + e.getMessage());
            }
            return;
        }

        editingPatch = null;
        loadYearChoices();
        loadPatches();
        showOnly(patchesMain);
    }

    @FXML
    public void deletePatch() {
        PatchRow selected = patchTable.getSelectionModel().getSelectedItem();
        if (selected == null) {
            showError("Select a patch row in the table first.");
            return;
        }
        if (conn == null) { showError("Not connected to the database."); return; }

        if (!confirm("Delete Patch " + selected.number() + "?")) return;

        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Patch WHERE patch_number = ?")) {
            ps.setString(1, selected.number());
            ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                showError("Cannot delete Patch " + selected.number()
                        + " because it still has linked patch changes or champion stats. Delete those first.");
            } else {
                showError("Database Error: " + e.getMessage());
            }
            return;
        }
        loadYearChoices();
        loadPatches();
    }

    @FXML
    public void returnPatchesMain() {
        editingPatch = null;
        editingChange = null;
        selectedChange = null;
        selectedChangeCard = null;
        currentPatch = null;
        loadPatches();
        showOnly(patchesMain);
    }

    private void openPatchDetails(PatchRow patch) {
        currentPatch = patch;
        detailTitleLabel.setText("Patch " + patch.number());
        detailSummaryLabel.setText(patch.summary() == null || patch.summary().isBlank()
                ? "No patch notes summary recorded." : patch.summary());
        loadPatchChanges();
        showOnly(patchDetailsView);
    }

    private void loadPatchChanges() {
        detailChangesBox.getChildren().clear();
        selectedChange = null;
        selectedChangeCard = null;

        if (conn == null || currentPatch == null) return;

        List<ChangeRow> rows = new ArrayList<>();
        String sql = "SELECT pc.change_code, pc.champion_code, c.champion_name, pc.change_type, pc.change_description "
                   + "FROM Patch_Change pc "
                   + "JOIN Champion c ON c.champion_code = pc.champion_code "
                   + "WHERE pc.patch_number = ? "
                   + "ORDER BY pc.change_code";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, currentPatch.number());
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new ChangeRow(
                            rs.getInt("change_code"),
                            rs.getInt("champion_code"),
                            rs.getString("champion_name"),
                            rs.getString("change_type"),
                            rs.getString("change_description")));
                }
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
        }

        String rel = currentPatch.releaseDate() == null ? "Unknown date" : currentPatch.releaseDate();
        detailSubtitleLabel.setText(String.format("Released %s  •  %,d games analyzed  •  %d %s",
                rel, currentPatch.totalGames(), rows.size(), rows.size() == 1 ? "change" : "changes"));
        detailFooterLabel.setText(rows.size() + (rows.size() == 1 ? " change" : " changes")
                + " in patch " + currentPatch.number() + ".");

        if (rows.isEmpty()) {
            Label empty = new Label("No changes recorded for this patch yet. Click + Add Change to add one.");
            empty.getStyleClass().add("page-subtitle");
            HBox emptyCard = new HBox(empty);
            emptyCard.getStyleClass().add("card");
            detailChangesBox.getChildren().add(emptyCard);
            return;
        }

        for (ChangeRow row : rows) {
            detailChangesBox.getChildren().add(buildChangeCard(row));
        }
    }

    private HBox buildChangeCard(ChangeRow row) {
        String initial = row.champName() != null && !row.champName().isEmpty()
                ? row.champName().substring(0, 1).toUpperCase() : "?";
        Label avatar = new Label(initial);
        avatar.getStyleClass().add("avatar-sm");

        Label champName = new Label(row.champName());
        champName.getStyleClass().add("section-title");
        champName.setMinWidth(115);

        Label pcCode = new Label(String.format("PC-%03d", row.changeCode()));
        pcCode.getStyleClass().add("muted-note");
        pcCode.setMinWidth(70);

        String displayType = "Adjustment".equalsIgnoreCase(row.type()) ? "Adjust" : row.type();
        Label badge = new Label(displayType);
        badge.setAlignment(Pos.CENTER);
        badge.setMinWidth(76);
        badge.getStyleClass().add(badgeClass(row.type()));

        Label desc = new Label(row.desc() == null ? "" : row.desc());
        desc.getStyleClass().add("label");
        desc.setWrapText(true);
        HBox.setHgrow(desc, Priority.ALWAYS);
        desc.setMaxWidth(Double.MAX_VALUE);

        Label chCode = new Label(String.format("CH-%03d", row.champCode()));
        chCode.getStyleClass().add("muted-note");
        chCode.setMinWidth(65);

        HBox card = new HBox(14, avatar, champName, pcCode, badge, desc, chCode);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("change-card");

        card.setOnMouseClicked(e -> {
            if (selectedChangeCard != null) {
                selectedChangeCard.getStyleClass().remove("change-card-selected");
            }
            selectedChange = row;
            selectedChangeCard = card;
            card.getStyleClass().add("change-card-selected");
            if (e.getClickCount() == 2) {
                updateChange();
            }
        });
        return card;
    }

    @FXML
    public void addChange() {
        if (currentPatch == null) return;
        editingChange = null;
        changeFormTitle.setText("Add Change to Patch " + currentPatch.number());
        loadChampionChoices();
        changePatchField.setText(currentPatch.number());
        changeChampBox.setValue(null);
        changeTypeBox.setValue(null);
        changeDescArea.clear();
        showOnly(changeFormView);
    }

    @FXML
    public void updateChange() {
        if (selectedChange == null) {
            showError("Click a change row in the list first.");
            return;
        }
        editingChange = selectedChange;
        changeFormTitle.setText("Update Change " + String.format("PC-%03d", editingChange.changeCode()));
        loadChampionChoices();
        changePatchField.setText(currentPatch.number());
        for (ChampOption opt : changeChampBox.getItems()) {
            if (opt.code() == editingChange.champCode()) {
                changeChampBox.setValue(opt);
                break;
            }
        }
        String typeVal = "Adjust".equalsIgnoreCase(editingChange.type()) ? "Adjustment" : editingChange.type();
        changeTypeBox.setValue(typeVal);
        changeDescArea.setText(editingChange.desc() == null ? "" : editingChange.desc());
        showOnly(changeFormView);
    }

    @FXML
    public void saveChange() {
        if (conn == null) { showError("Not connected to the database."); return; }
        if (currentPatch == null) return;

        ChampOption champ = changeChampBox.getValue();
        String type = changeTypeBox.getValue();
        String desc = changeDescArea.getText() == null ? "" : changeDescArea.getText().trim();

        if (champ == null) { showError("Please select a champion."); return; }
        if (type == null)  { showError("Please select a change type."); return; }
        if (desc.isEmpty()){ showError("Change description is required."); return; }

        try {
            if (editingChange == null) {
                String sql = "INSERT INTO Patch_Change (patch_number, champion_code, change_type, change_description) "
                           + "VALUES (?,?,?,?)";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, currentPatch.number());
                    ps.setInt(2, champ.code());
                    ps.setString(3, type);
                    ps.setString(4, desc);
                    ps.executeUpdate();
                }
            } else {
                String sql = "UPDATE Patch_Change SET champion_code = ?, change_type = ?, change_description = ? "
                           + "WHERE change_code = ?";
                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setInt(1, champ.code());
                    ps.setString(2, type);
                    ps.setString(3, desc);
                    ps.setInt(4, editingChange.changeCode());
                    ps.executeUpdate();
                }
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }

        editingChange = null;
        loadPatchChanges();
        showOnly(patchDetailsView);
    }

    @FXML
    public void deleteChange() {
        if (selectedChange == null) {
            showError("Click a change row in the list first.");
            return;
        }
        if (conn == null) { showError("Not connected to the database."); return; }

        if (!confirm("Delete " + selectedChange.type() + " for " + selectedChange.champName()
                + " in Patch " + currentPatch.number() + "?")) {
            return;
        }

        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM Patch_Change WHERE change_code = ?")) {
            ps.setInt(1, selectedChange.changeCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        loadPatchChanges();
    }

    @FXML
    public void returnToDetails() {
        editingChange = null;
        showOnly(patchDetailsView);
    }

    private void loadChampionChoices() {
        changeChampBox.getItems().clear();
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT champion_code, champion_name FROM Champion ORDER BY champion_name");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                changeChampBox.getItems().add(new ChampOption(rs.getInt("champion_code"), rs.getString("champion_name")));
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
        }
    }

    private void showOnly(VBox target) {
        patchesMain.setVisible(target == patchesMain);
        patchFormView.setVisible(target == patchFormView);
        patchDetailsView.setVisible(target == patchDetailsView);
        changeFormView.setVisible(target == changeFormView);
    }

    private String badgeClass(String type) {
        if (type == null) return "badge-neutral";
        return switch (type.toLowerCase()) {
            case "buff" -> "badge-buff";
            case "nerf" -> "badge-nerf";
            case "adjust", "adjustment" -> "badge-adjust";
            default -> "badge-neutral";
        };
    }

    private int parseNonNegativeInt(TextField field, String label) {
        String text = field.getText() == null ? "" : field.getText().trim();
        if (text.isEmpty()) throw new IllegalArgumentException(label + " is required.");
        int value;
        try {
            value = Integer.parseInt(text);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(label + " must be a whole number.");
        }
        if (value < 0) throw new IllegalArgumentException(label + " cannot be negative.");
        return value;
    }

    private boolean confirm(String message) {
        Alert alert = new Alert(Alert.AlertType.CONFIRMATION, message, ButtonType.YES, ButtonType.NO);
        alert.setHeaderText(null);
        attachOwner(alert);
        Optional<ButtonType> ans = alert.showAndWait();
        return ans.isPresent() && ans.get() == ButtonType.YES;
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR, message);
        alert.setHeaderText(null);
        attachOwner(alert);
        alert.showAndWait();
    }

    private void attachOwner(Alert alert) {
        if (patchesMain != null && patchesMain.getScene() != null && patchesMain.getScene().getWindow() != null) {
            alert.initOwner(patchesMain.getScene().getWindow());
        }
    }
}