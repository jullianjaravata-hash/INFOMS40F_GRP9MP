package com.example.javafx_test;

import javafx.fxml.FXML;

public class HomeController {
    @FXML public void openTierReport()        { MainController.navigateToReport(0); }
    @FXML public void openLaneReport()        { MainController.navigateToReport(1); }
    @FXML public void openItemBuildReport()   { MainController.navigateToReport(2); }
    @FXML public void openPatchImpactReport() { MainController.navigateToReport(3); }
}