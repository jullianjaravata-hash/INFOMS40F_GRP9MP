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
    private static MainController instance;

    @FXML private BorderPane mainTab;
    @FXML private Button btnHome;
    @FXML private Button btnChampions;
    @FXML private Button btnAbilities;
    @FXML private Button btnItems;
    @FXML private Button btnPatches;
    @FXML private Button btnPatchChanges;
    @FXML private Button btnStats;
    @FXML private Button btnReports;

    private List<Button> navButtons;

    @FXML
    public void initialize() {
        instance = this;
        navButtons = List.of(btnHome, btnChampions, btnAbilities, btnItems,
                btnPatches, btnPatchChanges, btnStats, btnReports);
        switchToHome();
    }

    @FXML public void switchToHome()         { loadTab("HomeTab.fxml", btnHome); }
    @FXML public void switchToChampions()    { loadTab("ChampionsTab.fxml", btnChampions); }
    @FXML public void switchToAbilities()    { loadTab("AbilitiesTab.fxml", btnAbilities); }
    @FXML public void switchToItems()        { loadTab("ItemsTab.fxml", btnItems); }
    @FXML public void switchToPatches()      { loadTab("PatchesTab.fxml", btnPatches); }
    @FXML public void switchToPatchChanges() { loadTab("PatchChangesTab.fxml", btnPatchChanges); }
    @FXML public void switchToStats()        { loadTab("ChampionStatsTab.fxml", btnStats); }
    @FXML public void switchToReports()      { openReport(0); }

    public static void navigateToReport(int reportTabIndex) {
        if (instance != null) {
            instance.openReport(reportTabIndex);
        }
    }

    private void openReport(int reportTabIndex) {
        setActiveNav(btnReports);
        FXMLLoader loader = loadView("ReportsTab.fxml");
        if (loader != null && loader.getController() instanceof ReportsController rc) {
            rc.selectReport(reportTabIndex);
        }
    }

    private void loadTab(String fxmlFile, Button activeButton) {
        setActiveNav(activeButton);
        loadView(fxmlFile);
    }

    private FXMLLoader loadView(String fxmlFile) {
        URL resource = getClass().getResource(fxmlFile);
        if (resource == null) {
            showFallback("Screen not found: " + fxmlFile);
            return null;
        }
        try {
            FXMLLoader loader = new FXMLLoader(resource);
            Parent view = loader.load();
            mainTab.setCenter(view);
            return loader;
        } catch (IOException e) {
            e.printStackTrace();
            showFallback("Failed to load " + fxmlFile + ": " + e.getMessage());
            return null;
        }
    }

    private void setActiveNav(Button active) {
        for (Button btn : navButtons) {
            btn.getStyleClass().remove("nav-btn-active");
        }
        if (active != null && !active.getStyleClass().contains("nav-btn-active")) {
            active.getStyleClass().add("nav-btn-active");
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