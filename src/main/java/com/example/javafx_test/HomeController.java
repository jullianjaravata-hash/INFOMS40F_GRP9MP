package com.example.javafx_test;

import javafx.fxml.FXML;
import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class HomeController {
    private static final int RECENT_LIMIT = 3;

    private static final int TIER = 0, LANE = 1, ITEM_BUILD = 2, PATCH_IMPACT = 3;

    @FXML private Label championsCountLabel;
    @FXML private Label abilitiesCountLabel;
    @FXML private Label itemsCountLabel;
    @FXML private Label patchesCountLabel;
    @FXML private VBox recentChangesBox;

    static Connection conn;

    private MainController main;

    public void setMainController(MainController main) {
        this.main = main;
    }

    @FXML
    public void initialize() {
        connectDatabase();
        loadCounts();
        loadRecentChanges();
    }

    private void connectDatabase() {
        String url = "jdbc:mysql://localhost:3306/leaguechampreport";
        String user = "root";
        String password = "NissanSkylineR34";

        try {
            if (conn != null && !conn.isClosed()) {
                return;
            }
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    private void loadCounts() {
        championsCountLabel.setText(count("SELECT COUNT(*) FROM Champion"));
        abilitiesCountLabel.setText(count("SELECT COUNT(*) FROM champion_ability"));
        itemsCountLabel.setText(count("SELECT COUNT(*) FROM item"));
        patchesCountLabel.setText(count("SELECT COUNT(*) FROM Patch"));
    }

    private String count(String sql) {
        if (conn == null) {
            return "—";
        }
        try (PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            return rs.next() ? String.valueOf(rs.getInt(1)) : "0";
        } catch (SQLException e) {
            System.out.println("Home count failed: " + e.getMessage());
            return "—";
        }
    }

    private void loadRecentChanges() {
        recentChangesBox.getChildren().clear();

        if (conn == null) {
            recentChangesBox.getChildren().add(messageCard(
                    "Could not load patch changes", "Check the database connection."));
            return;
        }

        String sql = "SELECT c.champion_name, pc.patch_number, pc.change_type, pc.change_description "
                   + "FROM Patch_Change pc "
                   + "JOIN Champion c ON c.champion_code = pc.champion_code "
                   + "JOIN Patch p ON p.patch_number = pc.patch_number "
                   + "ORDER BY p.release_date DESC, pc.change_code DESC "
                   + "LIMIT ?";

        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, RECENT_LIMIT);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    recentChangesBox.getChildren().add(buildChangeCard(
                            rs.getString("champion_name"),
                            rs.getString("patch_number"),
                            rs.getString("change_type"),
                            rs.getString("change_description")));
                }
            }
        } catch (SQLException e) {
            System.out.println("Home recent changes failed: " + e.getMessage());
            recentChangesBox.getChildren().add(messageCard(
                    "Could not load patch changes", "Check the database connection."));
            return;
        }

        if (recentChangesBox.getChildren().isEmpty()) {
            recentChangesBox.getChildren().add(messageCard(
                    "No patch changes yet", "Add changes from the Patches tab and they will show up here."));
        }
    }

    private HBox buildChangeCard(String champion, String patch, String type, String desc) {
        Label name = new Label(champion);
        name.getStyleClass().add("section-title");

        String text = (desc == null || desc.isBlank()) ? "Patch " + patch : desc;
        Label description = new Label(text);
        description.getStyleClass().add("page-subtitle");
        description.setWrapText(true);

        VBox left = new VBox(3, name, description);
        HBox.setHgrow(left, Priority.ALWAYS);

        Label badge = new Label("Adjustment".equalsIgnoreCase(type) ? "Adjust" : type);
        badge.getStyleClass().add(badgeClass(type));
        badge.setMinWidth(76);
        badge.setAlignment(Pos.CENTER);

        HBox card = new HBox(12, left, badge);
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("card");
        return card;
    }

    private HBox messageCard(String title, String subtitle) {
        Label t = new Label(title);
        t.getStyleClass().add("section-title");
        Label s = new Label(subtitle);
        s.getStyleClass().add("page-subtitle");
        VBox box = new VBox(3, t, s);
        HBox.setHgrow(box, Priority.ALWAYS);
        HBox card = new HBox(12, box, new Region());
        card.setAlignment(Pos.CENTER_LEFT);
        card.getStyleClass().add("card");
        return card;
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

    @FXML public void openTierReport()        { openReport(TIER); }
    @FXML public void openLaneReport()        { openReport(LANE); }
    @FXML public void openItemBuildReport()   { openReport(ITEM_BUILD); }
    @FXML public void openPatchImpactReport() { openReport(PATCH_IMPACT); }

    private void openReport(int tabIndex) {
        if (main != null) {
            main.openReport(tabIndex);
        }
    }
}
