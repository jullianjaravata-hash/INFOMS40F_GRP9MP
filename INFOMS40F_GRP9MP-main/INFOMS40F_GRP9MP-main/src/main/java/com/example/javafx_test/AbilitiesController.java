package com.example.javafx_test;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.sql.*;

public class AbilitiesController {
    static Connection conn;

    @FXML
    public void initialize(){
        connectDatabase();
        getAbilities();
        setAbilityTable();
        getChampionOptions();
        championFilter.getItems().add("All");
        championFilter.getItems().addAll(availableChampions);
        championOwner.getItems().addAll(availableChampions);
        abilityKey.getItems().addAll(keyList);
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
    private VBox abilityMain;

    @FXML
    private VBox addAbilityView;

    @FXML
    private ObservableList<Ability> abilities = FXCollections.observableArrayList();

    @FXML
    private List<String> availableChampions = new ArrayList<>();

    @FXML
    private TableView<Ability> abilityTable;

    @FXML
    private TableColumn<Ability, Integer> Ability_Code;

    @FXML
    private TableColumn<Ability, Integer> Champion_Code;

    @FXML
    private TableColumn<Ability, String> Ability;

    @FXML
    private TableColumn<Ability, String> Key;

    @FXML
    private TableColumn<Ability, String> Description;

    @FXML
    private TableColumn<Ability, Float> Cooldown;

    @FXML
    private ComboBox <String> championFilter;

    @FXML
    private ComboBox <String> championOption;

    @FXML
    private TextField abilityName;

    @FXML
    private TextField abilityDesc;

    @FXML
    private TextField abilityCD;

    @FXML
    private ComboBox <String> championOwner;

    @FXML
    private ComboBox <String> abilityKey;

    private Ability editing;

    @FXML
    private static final List<String> keyList = List.of("Q", "W", "E", "R", "P");

    @FXML
    public void getAbilities(){
        String query = "SELECT ability_code, champion_code, ability_name, key_slot" +
                ", description, cooldown FROM champion_ability";


        boolean filtered = championFilter.getValue() != null && !championFilter.getValue().equals("All");


        if(filtered) {
            query += " WHERE champion_code IN (SELECT champion_code FROM champion WHERE champion_name = ?)";
        }

        try {
            PreparedStatement ps = conn.prepareStatement (query);

            if(filtered){
                ps.setString(1, championFilter.getValue());
            }

            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                abilities.add(new Ability(rs.getInt("ability_code"), rs.getInt("champion_code"), rs.getString("ability_name"),
                        rs.getString("key_slot"), rs.getString("description"), rs.getFloat("cooldown")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void setAbilityTable(){
        Ability_Code.setCellValueFactory(new PropertyValueFactory<>("abilityCode"));
        Champion_Code.setCellValueFactory(new PropertyValueFactory<>("championCode"));
        Ability.setCellValueFactory(new PropertyValueFactory<>("abilityName"));
        Key.setCellValueFactory(new PropertyValueFactory<>("keySlot"));
        Description.setCellValueFactory(new PropertyValueFactory<>("description"));
        Cooldown.setCellValueFactory(new PropertyValueFactory<>("cd"));

        abilityTable.setItems(abilities);
    }

    @FXML
    public void refreshAbilitiesTable(){
        abilities.clear();
        getAbilities();
        setAbilityTable();
    }

    @FXML
    public void getChampionOptions(){
        String query = "SELECT champion_name FROM champion";

        try {
            PreparedStatement ps = conn.prepareStatement (query);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                availableChampions.add(rs.getString("champion_name"));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void filterAbility(){ getAbilities(); refreshAbilitiesTable();}

    @FXML
    public void addAbility() {
        abilityMain.setVisible(false);
        addAbilityView.setVisible(true);
    }

    @FXML
    public void returnAbilityMain () {
        editing = null;
        emptyAddAbility();
        abilityMain.setVisible(true);
        addAbilityView.setVisible(false);
    }

    @FXML
    public void emptyAddAbility(){
        abilityName.clear();
        abilityDesc.clear();
        abilityCD.clear();
        championOwner.getSelectionModel().clearSelection();
        abilityKey.getSelectionModel().clearSelection();
    }

    @FXML
    public void saveAbility(){
        String name = abilityName.getText().trim();
        String desc =  abilityDesc.getText().trim();
        String champion = championOwner.getValue();
        String key =  abilityKey.getValue();
        float cd;

        if(name.isEmpty()){
            showError("Please input ability name");
            return;
        }

        if(champion == null){
            showError("Please specify the owner champion");
            return;
        }

        if(key == null){
            showError("Please specify the key slot");
            return;
        }

        try{
            cd = Float.parseFloat(abilityCD.getText().trim());
        } catch (IllegalArgumentException e){
            showError("Database Error: " + e.getMessage());
            return;
        }

        try {
            String query = "SELECT champion_code FROM champion WHERE champion_name = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, champion);
            ResultSet rs = ps.executeQuery();
            rs.next();
            int code = rs.getInt("champion_code");

            if (editing == null) {
                query = "INSERT INTO champion_ability (champion_code, ability_name, key_slot, description, cooldown)" +
                        " VALUES (?,?,?,?,?)";

                ps = conn.prepareStatement(query);
                ps.setInt(1, code);
                ps.setString(2, name);
                ps.setString(3, key);
                ps.setString(4, desc);
                ps.setFloat(5, cd);
                ps.executeUpdate();
            } else {
                query = "UPDATE champion_ability SET champion_code = ?, ability_name = ?, key_slot = ?, description = ?, cooldown = ?" +
                        " WHERE ability_code = ?";

                ps = conn.prepareStatement(query);
                ps.setInt(1, code);
                ps.setString(2, name);
                ps.setString(3, key);
                ps.setString(4, desc);
                ps.setFloat(5, cd);
                ps.setInt(6, editing.getAbilityCode());
                ps.executeUpdate();
                editing = null;
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        refreshAbilitiesTable();
        returnAbilityMain();
    }

    @FXML
    public void updateAbility(){
        Ability ability = abilityTable.getSelectionModel().getSelectedItem();

        if (ability == null) {
            showError("Select a row in the table first.");
            return;
        }

        editing = ability;

        String query = "SELECT distinct champion_name FROM champion WHERE champion_code = ?";
        String championName = null;

        try {
            PreparedStatement ps = conn.prepareStatement (query);
            ps.setInt(1, editing.getChampionCode());
            ResultSet rs = ps.executeQuery();
            rs.next();
            championName = rs.getString("champion_name");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        abilityName.setText(editing.getAbilityName());
        abilityDesc.setText(editing.getDescription());
        abilityCD.setText(String.valueOf(editing.getCd()));
        championOwner.setValue(championName);
        abilityKey.setValue(editing.getKeySlot());

        addAbility();
    }

    @FXML
    public void deleteAbility(){
        Ability ability = abilityTable.getSelectionModel().getSelectedItem();

        if (ability == null) {
            showError("Select a row in the table first.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete the ability " + ability.getAbilityName() + " (" + ability.getKeySlot() + ")?",
                ButtonType.YES, ButtonType.NO);
        confirm.setHeaderText(null);
        confirm.initOwner(abilityMain.getScene().getWindow());
        Optional<ButtonType> answer = confirm.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.YES) {
            return;
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM champion_ability WHERE ability_code = ?")) {
            ps.setInt(1, ability.getAbilityCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        refreshAbilitiesTable();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(abilityMain.getScene().getWindow());
        alert.showAndWait();
    }
}
