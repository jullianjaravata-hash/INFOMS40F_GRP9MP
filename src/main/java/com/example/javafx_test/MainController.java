package com.example.javafx_test;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.geometry.Pos;
import javafx.scene.Parent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;

import java.io.IOException;
import java.net.URL;
import java.util.List;

public class MainController {
    @FXML private BorderPane mainTab;
    @FXML private Button btnHome, btnChampions, btnAbilities, btnItems, btnPatches, btnStats, btnReports;

    private List<Button> navButtons;

    @FXML
    public void initialize() {
        navButtons = List.of(btnHome, btnChampions, btnAbilities, btnItems, btnPatches, btnStats, btnReports);
        switchToHome();
    }

    @FXML public void switchToHome()      { loadTab("HomeTab.fxml", btnHome); }
    @FXML public void switchToChampions() { loadTab("ChampionsTab.fxml", btnChampions); }
    @FXML public void switchToAbilities() { loadTab("AbilitiesTab.fxml", btnAbilities); }
    @FXML public void switchToItems()     { loadTab("ItemsTab.fxml", btnItems); }
    @FXML public void switchToPatches()   { loadTab("PatchesTab.fxml", btnPatches); }
    @FXML public void switchToStats()     { loadTab("ChampionStatsTab.fxml", btnStats); }
    @FXML public void switchToReports()   { loadTab("ReportsTab.fxml", btnReports); }

    public void openReport(int tabIndex) {
        Object controller = loadTab("ReportsTab.fxml", btnReports);
        if (controller instanceof ReportsController reports) {
            reports.selectReport(tabIndex);
        }
    }

    private Object loadTab(String fxmlFile, Button activeButton) {
        for (Button btn : navButtons) {
            btn.getStyleClass().remove("nav-btn-active");
        }
        if (activeButton != null && !activeButton.getStyleClass().contains("nav-btn-active")) {
            activeButton.getStyleClass().add("nav-btn-active");
        }

        URL resource = getClass().getResource(fxmlFile);
        if (resource == null) {
            showFallback("Screen not found: " + fxmlFile);
            return null;
        }
        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Parent view = loader.load();
            Object controller = loader.getController();
            if (controller instanceof HomeController home) {
                home.setMainController(this);
            }
            mainTab.setCenter(view);
            return controller;
        } catch (IOException e) {
            e.printStackTrace();
            showFallback("Failed to load " + fxmlFile + ": " + e.getMessage());
            return null;
        }
    }

    private void showFallback(String message) {
        VBox box = new VBox(8, new Label("Unable to load screen"), new Label(message));
        box.setAlignment(Pos.CENTER);
        box.getStyleClass().add("page-container");
        box.getChildren().get(0).getStyleClass().add("section-title");
        box.getChildren().get(1).getStyleClass().add("page-subtitle");
        mainTab.setCenter(box);
    }
}
