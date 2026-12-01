package com.example.javafx_test;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.sql.*;

public class ItemsController {
    static Connection conn;

    @FXML
    public void initialize(){
        connectDatabase();
        getItems();
        setItemTable();
        categoryFilter.getItems().addAll("All");
        categoryFilter.getItems().addAll(itemCategories);
        itemCategoryBox.getItems().addAll(itemCategories);
    }

    @FXML
    public void connectDatabase(){
        String url = "jdbc:mysql://localhost:3306/leaguechampreport";
        String user = "root";
        String password = "root";

        try {
            conn = DriverManager.getConnection(url, user, password);
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

    @FXML
    private VBox itemsMain;

    @FXML
    private VBox itemFormView;


    @FXML
    private ObservableList<Item> items = FXCollections.observableArrayList();

    private static final List<String> itemCategories = List.of("Attack Damage", "Ability Power", "Defense");

    @FXML
    private ComboBox<String> categoryFilter;

    @FXML
    private TableView<Item> itemTable;

    @FXML
    private TableColumn<Item, Integer> colItemCode;

    @FXML
    private TableColumn<Item, String> colItemName;

    @FXML
    private TableColumn<Item, String> colItemCategory;

    @FXML
    private TableColumn<Item, Integer> colGoldCost;

    @FXML
    private TableColumn<Item, Boolean> colItemActive;

    @FXML
    private TableColumn<Item, String> colItemDesc;

    @FXML
    private TextField itemNameField;

    @FXML
    private TextField itemGoldField;
    @FXML
    private TextArea itemDescArea;

    @FXML
    private ComboBox<String> itemCategoryBox;

    @FXML
    private ToggleButton itemActiveToggle;

    private Item editing;

    public void getItems(){
        String query = "SELECT item_code, item_name, description, gold_cost" +
                ", item_category, active FROM item";


        boolean filtered = categoryFilter.getValue() != null && !categoryFilter.getValue().equals("All");


        if(filtered) {
            query += " WHERE item_category = ?";
        }

        try {
            PreparedStatement ps = conn.prepareStatement (query);

            if(filtered){
                ps.setString(1, categoryFilter.getValue());
            }

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                items.add(new Item(rs.getInt("item_code"), rs.getString("item_name"), rs.getString("description"),
                        rs.getInt("gold_cost"), rs.getString("item_category"), rs.getBoolean("active")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void setItemTable(){
        colItemCode.setCellValueFactory(new PropertyValueFactory<>("itemCode"));
        colItemName.setCellValueFactory(new PropertyValueFactory<>("itemName"));
        colItemDesc.setCellValueFactory(new PropertyValueFactory<>("itemDesc"));
        colGoldCost.setCellValueFactory(new PropertyValueFactory<>("itemCost"));
        colItemCategory.setCellValueFactory(new PropertyValueFactory<>("itemCat"));
        colItemActive.setCellValueFactory(new PropertyValueFactory<>("itemActive"));

        itemTable.setItems(items);
    }

    @FXML
    public void refreshItemTable(){
        items.clear();
        getItems();
        setItemTable();
    }

    @FXML
    public void saveItem(){
        String name = itemNameField.getText().trim();
        String desc =  itemDescArea.getText().trim();
        int cost;
        String category =  itemCategoryBox.getValue();
        boolean active = itemActiveToggle.isSelected();

        if(name.isEmpty()){
            showError("Please input item name");
            return;
        }

        if(category == null){
            showError("Please select item category");
            return;
        }

        try{
            cost = Integer.parseInt(itemGoldField.getText().trim());
        } catch (IllegalArgumentException e){
            showError("Database Error: " + e.getMessage());
            return;
        }

        try {

            if (editing == null) {
                String query = "INSERT INTO item (item_name, description, gold_cost, item_category, active)" +
                        " VALUES (?,?,?,?,?)";

                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, desc);
                ps.setInt(3, cost);
                ps.setString(4, category);
                ps.setBoolean(5, active);
                ps.executeUpdate();
            } else {
                String query = "UPDATE item SET item_name = ?, description = ?, gold_cost = ?, item_category = ?, active = ?" +
                        " WHERE item_code = ?";

                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, desc);
                ps.setInt(3, cost);
                ps.setString(4, category);
                ps.setBoolean(5, active);
                ps.setInt(6, editing.getItemCode());
                ps.executeUpdate();
                editing = null;
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        refreshItemTable();
        returnItemMain();
    }

    @FXML
    public void addItem(){
        itemsMain.setVisible(false);
        itemFormView.setVisible(true);
    }

    @FXML
    public void updateItem(){
        Item item = itemTable.getSelectionModel().getSelectedItem();

        if (item == null) {
            showError("Select a row in the table first.");
            return;
        }

        editing = item;

        itemNameField.setText(editing.getItemName());
        itemGoldField.setText(String.valueOf(editing.getItemCost()));
        itemDescArea.setText(editing.getItemDesc());
        itemCategoryBox.setValue(editing.getItemCat());
        itemActiveToggle.setSelected(editing.isItemActive());

        addItem();
    }

    @FXML
    public void returnItemMain(){
        editing = null;
        emptyAddItem();
        itemFormView.setVisible(false);
        itemsMain.setVisible(true);
    }

    public void emptyAddItem(){
        itemNameField.clear();
        itemGoldField.clear();
        itemDescArea.clear();
        itemCategoryBox.getSelectionModel().clearSelection();
        itemActiveToggle.setSelected(false);
    }

    @FXML
    public void deleteItem(){
        Item item = itemTable.getSelectionModel().getSelectedItem();

        if (item == null) {
            showError("Select a row in the table first.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete the item " + item.getItemName() + "?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.initOwner(itemsMain.getScene().getWindow());
        Optional<ButtonType> answer = confirm.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.YES) {
            return;
        }

        try (PreparedStatement ps = conn.prepareStatement("DELETE FROM item WHERE item_code = ?")) {
            ps.setInt(1, item.getItemCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            if (e.getErrorCode() == 1451) {
                showError("Cannot delete " + item.getItemName() + " because it is used in champion item builds. "
                        + "Delete those builds first, or set the item to Inactive instead.");
            } else {
                showError("Database Error: " + e.getMessage());
            }
            return;
        }
        refreshItemTable();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(itemsMain.getScene().getWindow());
        alert.showAndWait();
    }
}
