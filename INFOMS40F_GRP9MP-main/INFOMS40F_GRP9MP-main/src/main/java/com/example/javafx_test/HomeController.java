package com.example.javafx_test;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.sql.*;

public class HomeController {
    private static final String DB_URL  = "jdbc:mysql://localhost:3306/leaguechampreport";
    private static final String DB_USER = "root";
    private static final String DB_PASS = "root";
    private static final int RECENT_LIMIT = 5;

    private static Connection conn;

    @FXML private Label championsCountLabel, abilitiesCountLabel, itemsCountLabel, patchesCountLabel;
    @FXML private VBox recentChangesBox;

    @FXML
    public void initialize() {
        connectDatabase();
        loadCounts();
        loadRecentChanges();
    }

    private void connectDatabase() {
        try {
            if (conn != null && !conn.isClosed()) return;
            conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
        } catch (SQLException e) {
            System.out.println("Database connection failed: " + e.getMessage());
        }
    }

    private void loadCounts() {
        championsCountLabel.setText(count("Champion"));
        abilitiesCountLabel.setText(count("champion_ability"));
        itemsCountLabel.setText(count("Item"));
        patchesCountLabel.setText(count("Patch"));
    }

    private String count(String table) {
        if (conn == null) return "—";
        try (PreparedStatement ps = conn.prepareStatement("SELECT COUNT(*) FROM " + table);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? String.format("%,d", rs.getInt(1)) : "0";
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            return "—";
        }
    }

    private void loadRecentChanges() {
        recentChangesBox.getChildren().clear();
        if (conn == null) {
            recentChangesBox.getChildren().add(messageCard("Database not connected",
                    "Connect MySQL to see recent patch changes."));
            return;
        }

        String sql = "SELECT c.champion_name, pc.patch_number, pc.change_type, pc.change_description "
                   + "FROM Patch_Change pc "
                   + "JOIN Champion c ON c.champion_code = pc.champion_code "
                   + "JOIN Patch p ON p.patch_number = pc.patch_number "
                   + "ORDER BY p.release_date DESC, pc.change_code DESC "
                   + "LIMIT " + RECENT_LIMIT;

        try (PreparedStatement ps = conn.prepareStatement(sql); ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                recentChangesBox.getChildren().add(changeCard(
                        rs.getString("champion_name"), rs.getString("patch_number"),
                        rs.getString("change_type"), rs.getString("change_description")));
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
            recentChangesBox.getChildren().add(messageCard("Could not load patch changes", e.getMessage()));
            return;
        }

        if (recentChangesBox.getChildren().isEmpty()) {
            recentChangesBox.getChildren().add(messageCard("No patch changes yet",
                    "Add changes from a patch's details screen on the Patches tab."));
        }
    }

    private HBox changeCard(String champ, String patch, String type, String desc) {
        Label title = new Label(champ + "  -  Patch " + patch);
        title.getStyleClass().add("section-title");
        Label sub = new Label(desc == null ? "" : desc);
        sub.getStyleClass().add("page-subtitle");
        sub.setWrapText(true);
        VBox text = new VBox(3, title, sub);
        HBox.setHgrow(text, Priority.ALWAYS);

        String t = type == null ? "" : type.toLowerCase();
        Label badge = new Label(t.startsWith("adjust") ? "Adjust" : type);
        badge.getStyleClass().add(t.startsWith("buff") ? "badge-buff"
                : t.startsWith("nerf") ? "badge-nerf"
                : t.startsWith("adjust") ? "badge-adjust" : "badge-neutral");

        HBox card = new HBox(12, text, new Region(), badge);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("card");
        return card;
    }

    private HBox messageCard(String title, String subtitle) {
        Label t = new Label(title);
        t.getStyleClass().add("section-title");
        Label s = new Label(subtitle);
        s.getStyleClass().add("page-subtitle");
        s.setWrapText(true);
        HBox card = new HBox(new VBox(3, t, s));
        card.getStyleClass().add("card");
        return card;
    }

    @FXML public void openTierReport()        { MainController.showReport(0); }
    @FXML public void openLaneReport()        { MainController.showReport(1); }
    @FXML public void openItemBuildReport()   { MainController.showReport(2); }
    @FXML public void openPatchImpactReport() { MainController.showReport(3); }
}
