package com.example.javafx_test;

import javafx.collections.ObservableList;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.*;
import javafx.scene.layout.*;
import java.sql.*;
import java.util.List;
import java.util.Optional;

public class  ChampionsController{
    static Connection conn;

    @FXML
    public void initialize(){
        connectDatabase();
        getChampions();
        setChampionTable();
        classFilter.getItems().add("All");
        classFilter.getItems().addAll(championClasses);
        championClass.getItems().addAll(championClasses);
        championActive.setText("Champion is Inactive");
        championActive.selectedProperty().addListener((obs, was, isNow) ->
                championActive.setText(isNow ? "Champion is Active" : "Champion is Inactive"));
    }

    @FXML
    private VBox championsMain;

    private ObservableList<Champion> champions = FXCollections.observableArrayList();

    private static final List<String> championClasses = List.of(
            "Fighter", "Tank", "Mage", "Support", "Assassin", "Marksman"
    );

    @FXML
    private ComboBox <String> classFilter;

    @FXML
    private TextField championName;

    @FXML
    private TextField championTitle;

    @FXML
    private TextField championResource;

    @FXML
    private TextField championHP;

    @FXML
    private TextField championRange;

    @FXML
    private TextField championRelease;

    @FXML
    private ComboBox <String> championClass;

    @FXML
    ToggleButton championActive;

    @FXML
    private VBox addChampionView;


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
    private TableView<Champion> championTable;

    @FXML
    private TableColumn<Champion, Integer> Code;

    @FXML
    private TableColumn<Champion, String> Name;

    @FXML
    private TableColumn<Champion, String> Title;

    @FXML
    private TableColumn<Champion, String> Class;

    @FXML
    private TableColumn<Champion, String> Resource;

    @FXML
    private TableColumn<Champion, Integer> HP;

    @FXML
    private TableColumn<Champion, Integer> Range;

    @FXML
    private TableColumn<Champion, Boolean> Active;

    @FXML
    private Champion editing;

    @FXML
    public void getChampions(){
        String query = "SELECT champion_code, champion_name, title, class" +
                ", resource_type, base_HP, attack_range, release_date, active " +
                "FROM Champion";

        boolean filtered = classFilter.getValue() != null && !classFilter.getValue().equals("All");

        if(filtered){
            query += " WHERE class = ?";
        }

        try {
            PreparedStatement ps = conn.prepareStatement (query);

            if(filtered){
                ps.setString(1, classFilter.getValue());
            }
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                champions.add(new Champion(rs.getInt("champion_code"), rs.getString("champion_name"), rs.getString("title"),
                                    rs.getString("class"), rs.getString("resource_type"), rs.getInt("base_HP"),
                                    rs.getInt("attack_range"), rs.getString("release_date"), rs.getBoolean("active")));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    @FXML
    public void setChampionTable(){
        Code.setCellValueFactory(new PropertyValueFactory<>("code"));
        Name.setCellValueFactory(new PropertyValueFactory<>("name"));
        Title.setCellValueFactory(new PropertyValueFactory<>("title"));
        Class.setCellValueFactory(new PropertyValueFactory<>("champClass"));
        Resource.setCellValueFactory(new PropertyValueFactory<>("resource"));
        HP.setCellValueFactory(new PropertyValueFactory<>("hp"));
        Range.setCellValueFactory(new PropertyValueFactory<>("range"));
        Active.setCellValueFactory(new PropertyValueFactory<>("active"));
        Active.setCellFactory(col -> new TableCell<>() {
            @Override
            protected void updateItem(Boolean value, boolean empty) {
                super.updateItem(value, empty);
                setText(empty || value == null ? null : (value ? "Active" : "Inactive"));
            }
        });

        championTable.setItems(champions);
    }

    @FXML
    public void refreshChampionTable(){
        champions.clear();
        getChampions();
        setChampionTable();
    }

    @FXML
    public void addChampions(){
        championsMain.setVisible(false);
        addChampionView.setVisible(true);
    }

    @FXML
    public void returnMainView(){
        editing = null;
        emptyAddChamp();
        addChampionView.setVisible(false);
        championsMain.setVisible(true);
    }

    @FXML
    public void saveChampion(){
        String name = championName.getText().trim();
        String title = championTitle.getText().trim();
        String champClass = championClass.getValue();
        String resource = championResource.getText().trim();
        String releaseDate = championRelease.getText().trim();
        int hp;
        int range;
        boolean active = championActive.isSelected();

        if (name.isEmpty()){
            showError("Please input champion name");
            return;
        }
        if (title.isEmpty()){
            showError("Please input champion title");
            return;
        }
        if (champClass == null){
            showError("Please input champion class");
            return;
        }
        if (resource.isEmpty()){
            showError("Please input champion resource");
            return;
        }

        try{
            hp = Integer.parseInt(championHP.getText().trim());
            range = Integer.parseInt(championRange.getText().trim());
            java.sql.Date.valueOf(releaseDate);
        } catch (IllegalArgumentException e){
            showError("Database Error: " + e.getMessage());
            return;
        }

        try {
            if (editing == null) {
                String query = "INSERT INTO Champion (champion_name, title, class" +
                        ",resource_type, base_HP, attack_range, release_date, active)" +
                        "VALUES (?,?,?,?,?,?,?,?)";

                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, title);
                ps.setString(3, champClass);
                ps.setString(4, resource);
                ps.setInt(5, hp);
                ps.setInt(6, range);
                ps.setDate(7, java.sql.Date.valueOf(releaseDate));
                ps.setBoolean(8, active);
                ps.executeUpdate();
            } else {
                String query = "UPDATE Champion SET champion_name = ?, title = ?, class = ?, resource_type = ?" +
                        ", base_HP = ?, attack_range = ?, release_date = ?, active = ? " +
                        "WHERE champion_code = ?";

                PreparedStatement ps = conn.prepareStatement(query);
                ps.setString(1, name);
                ps.setString(2, title);
                ps.setString(3, champClass);
                ps.setString(4, resource);
                ps.setInt(5, hp);
                ps.setInt(6, range);
                ps.setDate(7, java.sql.Date.valueOf(releaseDate));
                ps.setBoolean(8, active);
                ps.setInt(9, editing.getCode());
                ps.executeUpdate();

                editing = null;
            }
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }

        refreshChampionTable();
        returnMainView();
    }

    @FXML
    public void emptyAddChamp(){
        championName.clear();
        championTitle.clear();
        championClass.getSelectionModel().clearSelection();
        championResource.clear();
        championHP.clear();
        championRange.clear();
        championRelease.clear();
        championActive.setSelected(false);
    }

    @FXML
    public void deleteChampion(){
        Champion champion = championTable.getSelectionModel().getSelectedItem();

        if (champion == null) {
            showError("Select a row in the table first.");
            return;
        }

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION,
                "Delete the champion " + champion.getName() +
                " From the table?",
                ButtonType.YES, ButtonType.NO);
        confirm.initOwner(championsMain.getScene().getWindow());
        Optional<ButtonType> answer = confirm.showAndWait();
        if (answer.isEmpty() || answer.get() != ButtonType.YES) {
            return;
        }

        try (PreparedStatement ps = conn.prepareStatement(
                "DELETE FROM Champion WHERE champion_code = ?")) {
            ps.setInt(1, champion.getCode());
            ps.executeUpdate();
        } catch (SQLException e) {
            showError("Database Error: " + e.getMessage());
            return;
        }
        refreshChampionTable();
    }

    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.initOwner(championsMain.getScene().getWindow());
        alert.showAndWait();
    }

    @FXML
    public void updateChampion(){
        Champion champion = championTable.getSelectionModel().getSelectedItem();

        if (champion == null) {
            showError("Select a row in the table first.");
            return;
        }

        editing = champion;

        championName.setText(champion.getName());
        championTitle.setText(champion.getTitle());
        championResource.setText(champion.getResource());
        championHP.setText(String.valueOf(champion.getHp()));
        championRange.setText(String.valueOf(champion.getRange()));
        championRelease.setText(champion.getReleaseDate());
        championClass.setValue(champion.getChampClass());
        championActive.setSelected(champion.isActive());

        addChampions();
    }

    @FXML
    public void filterClass(){ getChampions(); refreshChampionTable(); }

}
