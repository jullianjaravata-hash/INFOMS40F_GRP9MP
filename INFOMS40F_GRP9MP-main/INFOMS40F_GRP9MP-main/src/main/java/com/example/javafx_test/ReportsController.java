package com.example.javafx_test;

import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.sql.*;
import java.time.LocalDate;
import java.time.Month;
import java.time.Year;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ReportsController {

    // ===== Schema names that were NOT visible in the code - change if yours differ =====
    private static final String BUILD_TABLE     = "Champion_Item_Build";
    private static final String BUILD_COUNT_COL = "times_built";
    // ===================================================================================

    private static final String DB_URL  = "jdbc:mysql://localhost:3306/leaguechampreport";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";

    private static Connection conn;

    @FXML private TabPane reportsTabPane;

    @FXML private ComboBox<Integer> tierYearBox, laneYearBox, itemYearBox, impactYearBox;
    @FXML private ComboBox<String> tierMonthBox, laneMonthBox, itemMonthBox, impactMonthBox;
    @FXML private ComboBox<String> itemChampBox;
    @FXML private Label tierStatusLabel, laneStatusLabel, itemStatusLabel, impactStatusLabel;

    // Champion Tier
    @FXML private TableView<TierRow> tierTable;
    @FXML private TableColumn<TierRow, String> tierChampCol, tierClassCol, tierGamesCol, tierWinCol, tierPickCol, tierBanCol;
    @FXML private Label highestWinLabel, highestWinChamp, mostPickedLabel, mostPickedChamp, mostBannedLabel, mostBannedChamp;

    // Lane Distribution
    @FXML private TableView<LaneRow> laneTable;
    @FXML private TableColumn<LaneRow, String> laneChampCol, laneTopCol, laneJungleCol, laneMidCol, laneBotCol, laneSupCol, laneTotalCol;

    // Item Build
    @FXML private TableView<BuildRow> itemBuildTable;
    @FXML private TableColumn<BuildRow, String> itemRankCol, itemNameCol, itemBuiltCol, itemPctCol;
    @FXML private BarChart<Number, String> itemBuildChart;

    // Patch Impact
    @FXML private VBox impactRowsBox;

    private record TierRow(String champ, String cls, int games, double win, double pick, double ban) {}
    private record LaneRow(String champ, int[] games, int total) {}
    private record BuildRow(int rank, String item, int built, double pct) {}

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

        setupColumns();
        connectDatabase();
        loadChampionNames();
    }

    public void selectReport(int tabIndex) {
        if (tabIndex >= 0 && tabIndex < reportsTabPane.getTabs().size()) {
            reportsTabPane.getSelectionModel().select(tabIndex);
        }
    }

    private void setupColumns() {
        tierChampCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().champ()));
        tierClassCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().cls()));
        tierGamesCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%,d", c.getValue().games())));
        tierWinCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(pct(c.getValue().win())));
        tierPickCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(pct(c.getValue().pick())));
        tierBanCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(pct(c.getValue().ban())));

        laneChampCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().champ()));
        laneTopCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(laneCell(c.getValue(), 0)));
        laneJungleCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(laneCell(c.getValue(), 1)));
        laneMidCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(laneCell(c.getValue(), 2)));
        laneBotCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(laneCell(c.getValue(), 3)));
        laneSupCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(laneCell(c.getValue(), 4)));
        laneTotalCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%,d", c.getValue().total())));

        itemRankCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.valueOf(c.getValue().rank())));
        itemNameCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().item()));
        itemBuiltCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(String.format("%,d", c.getValue().built())));
        itemPctCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(pct(c.getValue().pct())));
    }

    // ------------------------------------------------------------------
    // 1. Champion Tier Report
    // ------------------------------------------------------------------
    @FXML
    public void generateTierReport() {
        if (!validateYearMonth(tierYearBox, tierMonthBox)) return;
        if (!ensureConnected(tierStatusLabel)) return;
        LocalDate start = monthStart(tierYearBox, tierMonthBox);
        Date s = Date.valueOf(start), e = Date.valueOf(start.plusMonths(1));

        String sql =
                "SELECT c.champion_name, c.class, SUM(st.games_played) AS g, SUM(st.wins) AS w, " +
                "       SUM(st.bans) AS b, t.total " +
                "FROM Champion_Patch_Stats st " +
                "JOIN Champion c ON c.champion_code = st.champion_code " +
                "JOIN Patch p ON p.patch_number = st.patch_number " +
                "CROSS JOIN (SELECT COALESCE(SUM(total_games_analyzed), 0) AS total FROM Patch " +
                "            WHERE release_date >= ? AND release_date < ?) t " +
                "WHERE p.release_date >= ? AND p.release_date < ? " +
                "GROUP BY c.champion_code, c.champion_name, c.class, t.total " +
                "ORDER BY c.champion_name";

        List<TierRow> rows = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, s); ps.setDate(2, e); ps.setDate(3, s); ps.setDate(4, e);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    int g = rs.getInt("g"), w = rs.getInt("w"), b = rs.getInt("b"), total = rs.getInt("total");
                    rows.add(new TierRow(rs.getString("champion_name"), rs.getString("class"), g,
                            g > 0 ? 100.0 * w / g : 0,
                            total > 0 ? 100.0 * g / total : 0,
                            total > 0 ? 100.0 * b / total : 0));
                }
            }
        } catch (SQLException ex) {
            showError("Database Error: " + ex.getMessage());
            return;
        }

        tierTable.getItems().setAll(rows);
        tierTable.getSortOrder().clear();
        tierTable.getItems().sort((a, b) -> Double.compare(b.win(), a.win()));

        resetKpi(highestWinLabel, highestWinChamp);
        resetKpi(mostPickedLabel, mostPickedChamp);
        resetKpi(mostBannedLabel, mostBannedChamp);
        if (rows.isEmpty()) {
            tierStatusLabel.setText("No data for " + label(tierYearBox, tierMonthBox) + ".");
            return;
        }
        TierRow bestWin = rows.stream().max((a, b) -> Double.compare(a.win(), b.win())).get();
        TierRow bestPick = rows.stream().max((a, b) -> Double.compare(a.pick(), b.pick())).get();
        TierRow bestBan = rows.stream().max((a, b) -> Double.compare(a.ban(), b.ban())).get();
        highestWinLabel.setText(pct(bestWin.win()));   highestWinChamp.setText(bestWin.champ());
        mostPickedLabel.setText(pct(bestPick.pick())); mostPickedChamp.setText(bestPick.champ());
        mostBannedLabel.setText(pct(bestBan.ban()));   mostBannedChamp.setText(bestBan.champ());
        tierStatusLabel.setText(rows.size() + " champions - " + label(tierYearBox, tierMonthBox));
    }

    // ------------------------------------------------------------------
    // 2. Lane Distribution Report
    // ------------------------------------------------------------------
    @FXML
    public void generateLaneReport() {
        if (!validateYearMonth(laneYearBox, laneMonthBox)) return;
        if (!ensureConnected(laneStatusLabel)) return;
        LocalDate start = monthStart(laneYearBox, laneMonthBox);

        String sql =
                "SELECT c.champion_name, " +
                "  SUM(CASE WHEN st.lane = 'Top' THEN st.games_played ELSE 0 END) AS top_g, " +
                "  SUM(CASE WHEN st.lane = 'Jungle' THEN st.games_played ELSE 0 END) AS jg_g, " +
                "  SUM(CASE WHEN st.lane = 'Mid' THEN st.games_played ELSE 0 END) AS mid_g, " +
                "  SUM(CASE WHEN st.lane = 'Bot' THEN st.games_played ELSE 0 END) AS bot_g, " +
                "  SUM(CASE WHEN st.lane = 'Support' THEN st.games_played ELSE 0 END) AS sup_g, " +
                "  SUM(st.games_played) AS total " +
                "FROM Champion_Patch_Stats st " +
                "JOIN Champion c ON c.champion_code = st.champion_code " +
                "JOIN Patch p ON p.patch_number = st.patch_number " +
                "WHERE p.release_date >= ? AND p.release_date < ? " +
                "GROUP BY c.champion_code, c.champion_name " +
                "ORDER BY total DESC";

        List<LaneRow> rows = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, Date.valueOf(start));
            ps.setDate(2, Date.valueOf(start.plusMonths(1)));
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    rows.add(new LaneRow(rs.getString("champion_name"),
                            new int[]{rs.getInt("top_g"), rs.getInt("jg_g"), rs.getInt("mid_g"),
                                      rs.getInt("bot_g"), rs.getInt("sup_g")},
                            rs.getInt("total")));
                }
            }
        } catch (SQLException ex) {
            showError("Database Error: " + ex.getMessage());
            return;
        }

        laneTable.getItems().setAll(rows);
        laneStatusLabel.setText(rows.isEmpty()
                ? "No data for " + label(laneYearBox, laneMonthBox) + "."
                : rows.size() + " champions - " + label(laneYearBox, laneMonthBox));
    }

    // ------------------------------------------------------------------
    // 3. Item Build Report (top 5 items for a champion)
    // ------------------------------------------------------------------
    @FXML
    public void generateItemBuildReport() {
        if (!validateYearMonth(itemYearBox, itemMonthBox)) return;
        if (itemChampBox.getValue() == null) {
            showAlert("Please select a champion for the Item Build Report.");
            return;
        }
        if (!ensureConnected(itemStatusLabel)) return;
        LocalDate start = monthStart(itemYearBox, itemMonthBox);
        Date s = Date.valueOf(start), e = Date.valueOf(start.plusMonths(1));
        String champ = itemChampBox.getValue();

        String sql =
                "SELECT i.item_name, SUM(b." + BUILD_COUNT_COL + ") AS built, t.total " +
                "FROM " + BUILD_TABLE + " b " +
                "JOIN Champion c ON c.champion_code = b.champion_code " +
                "JOIN Item i ON i.item_code = b.item_code " +
                "JOIN Patch p ON p.patch_number = b.patch_number " +
                "CROSS JOIN (SELECT COALESCE(SUM(b2." + BUILD_COUNT_COL + "), 0) AS total " +
                "            FROM " + BUILD_TABLE + " b2 " +
                "            JOIN Champion c2 ON c2.champion_code = b2.champion_code " +
                "            JOIN Patch p2 ON p2.patch_number = b2.patch_number " +
                "            WHERE c2.champion_name = ? AND p2.release_date >= ? AND p2.release_date < ?) t " +
                "WHERE c.champion_name = ? AND p.release_date >= ? AND p.release_date < ? " +
                "GROUP BY i.item_code, i.item_name, t.total " +
                "ORDER BY built DESC LIMIT 5";

        List<BuildRow> rows = new ArrayList<>();
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, champ); ps.setDate(2, s); ps.setDate(3, e);
            ps.setString(4, champ); ps.setDate(5, s); ps.setDate(6, e);
            try (ResultSet rs = ps.executeQuery()) {
                int rank = 1;
                while (rs.next()) {
                    int built = rs.getInt("built"), total = rs.getInt("total");
                    rows.add(new BuildRow(rank++, rs.getString("item_name"), built,
                            total > 0 ? 100.0 * built / total : 0));
                }
            }
        } catch (SQLException ex) {
            showError("Database Error: " + ex.getMessage());
            return;
        }

        itemBuildTable.getItems().setAll(rows);
        itemBuildChart.getData().clear();
        XYChart.Series<Number, String> series = new XYChart.Series<>();
        for (BuildRow r : rows) {
            series.getData().add(new XYChart.Data<>(r.pct(), r.item()));
        }
        itemBuildChart.getData().add(series);

        itemStatusLabel.setText(rows.isEmpty()
                ? "No build data for " + champ + " in " + label(itemYearBox, itemMonthBox) + "."
                : "Top " + rows.size() + " items - " + champ + " - " + label(itemYearBox, itemMonthBox));
    }

    // ------------------------------------------------------------------
    // 4. Patch Impact Report
    // ------------------------------------------------------------------
    @FXML
    public void generatePatchImpactReport() {
        if (!validateYearMonth(impactYearBox, impactMonthBox)) return;
        if (!ensureConnected(impactStatusLabel)) return;
        LocalDate start = monthStart(impactYearBox, impactMonthBox);
        Date prev = Date.valueOf(start.minusMonths(1));
        Date s = Date.valueOf(start), e = Date.valueOf(start.plusMonths(1));

        // win rate of the champion over patches released in [?, ?)
        String wr =
                "(SELECT 100 * SUM(st.wins) / NULLIF(SUM(st.games_played), 0) " +
                " FROM Champion_Patch_Stats st JOIN Patch pp ON pp.patch_number = st.patch_number " +
                " WHERE st.champion_code = pc.champion_code " +
                " AND pp.release_date >= ? AND pp.release_date < ?)";

        String sql =
                "SELECT c.champion_name, pc.patch_number, pc.change_type, pc.change_description, " +
                "       " + wr + " AS wr_before, " + wr + " AS wr_after " +
                "FROM Patch_Change pc " +
                "JOIN Champion c ON c.champion_code = pc.champion_code " +
                "JOIN Patch p ON p.patch_number = pc.patch_number " +
                "WHERE p.release_date >= ? AND p.release_date < ? " +
                "ORDER BY c.champion_name, p.release_date";

        impactRowsBox.getChildren().clear();
        int count = 0;
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setDate(1, prev); ps.setDate(2, s);   // before = previous month
            ps.setDate(3, s);    ps.setDate(4, e);   // after  = selected month
            ps.setDate(5, s);    ps.setDate(6, e);   // changes released in selected month
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    Double before = rs.getObject("wr_before") == null ? null : rs.getDouble("wr_before");
                    Double after = rs.getObject("wr_after") == null ? null : rs.getDouble("wr_after");
                    impactRowsBox.getChildren().add(buildImpactCard(
                            rs.getString("champion_name"), rs.getString("patch_number"),
                            rs.getString("change_type"), rs.getString("change_description"),
                            before, after));
                    count++;
                }
            }
        } catch (SQLException ex) {
            showError("Database Error: " + ex.getMessage());
            return;
        }

        if (count == 0) {
            Label none = new Label("No patch changes found for " + label(impactYearBox, impactMonthBox) + ".");
            none.getStyleClass().add("page-subtitle");
            HBox card = new HBox(none);
            card.getStyleClass().add("card");
            impactRowsBox.getChildren().add(card);
            impactStatusLabel.setText("No data.");
        } else {
            impactStatusLabel.setText(count + " changes - " + label(impactYearBox, impactMonthBox)
                    + " (win rate vs. previous month)");
        }
    }

    private HBox buildImpactCard(String champ, String patch, String type, String desc, Double before, Double after) {
        Label avatar = new Label(champ.substring(0, Math.min(2, champ.length())).toUpperCase());
        avatar.getStyleClass().add("avatar-sm");

        Label title = new Label(champ + "  -  Patch " + patch);
        title.getStyleClass().add("section-title");
        Label description = new Label(desc == null ? "" : desc);
        description.getStyleClass().add("page-subtitle");
        description.setWrapText(true);
        VBox text = new VBox(3, title, description);
        HBox.setHgrow(text, Priority.ALWAYS);

        Label badge = new Label(type);
        String t = type == null ? "" : type.toLowerCase();
        badge.getStyleClass().add(t.startsWith("buff") ? "badge-buff" : t.startsWith("nerf") ? "badge-nerf" : "badge-adjust");

        String winText;
        if (before == null || after == null) {
            winText = "Win rate: " + (before == null ? "—" : pct(before)) + " → " + (after == null ? "—" : pct(after));
        } else {
            double d = after - before;
            winText = String.format("Win rate: %.1f%% → %.1f%%  (%+.1f)", before, after, d);
        }
        Label win = new Label(winText);
        win.getStyleClass().add("kpi-label");

        Region spacer = new Region();
        HBox card = new HBox(12, avatar, text, spacer, badge, win);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("card");
        return card;
    }

    // ------------------------------------------------------------------
    // Helpers
    // ------------------------------------------------------------------
    private void connectDatabase() {
        try {
            if (conn != null && !conn.isClosed()) return;
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private boolean ensureConnected(Label status) {
        connectDatabase();
        if (conn == null) {
            status.setText("Not connected to the database.");
            showError("Not connected to the database.");
            return false;
        }
        return true;
    }

    private void loadChampionNames() {
        if (conn == null) return;
        try (PreparedStatement ps = conn.prepareStatement(
                "SELECT champion_name FROM Champion ORDER BY champion_name");
             ResultSet rs = ps.executeQuery()) {
            itemChampBox.getItems().clear();
            while (rs.next()) {
                itemChampBox.getItems().add(rs.getString("champion_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private static String pct(double v) { return String.format("%.1f%%", v); }

    private static String laneCell(LaneRow r, int i) {
        int g = r.games()[i];
        double p = r.total() > 0 ? 100.0 * g / r.total() : 0;
        return String.format("%,d (%.1f%%)", g, p);
    }

    private void resetKpi(Label value, Label champ) {
        value.setText("—");
        champ.setText("No data");
    }

    private LocalDate monthStart(ComboBox<Integer> yearBox, ComboBox<String> monthBox) {
        int month = monthBox.getItems().indexOf(monthBox.getValue()) + 1;
        return LocalDate.of(yearBox.getValue(), month, 1);
    }

    private String label(ComboBox<Integer> yearBox, ComboBox<String> monthBox) {
        return monthBox.getValue() + " " + yearBox.getValue();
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

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR, msg);
        alert.setHeaderText(null);
        alert.showAndWait();
    }
}
