package com.example.miniproject1javafx;

import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.*;
import javafx.stage.Stage;

public class HelloApplication extends Application {

    Stage primaryStage;
    Scene loginScene, mainScene;

    ObservableList<Employee> employeeList = FXCollections.observableArrayList();

    @Override
    public void start(Stage stage) {
        primaryStage = stage;

        createLoginScene();
        createMainScene();

        primaryStage.setTitle("Employee Management System");
        primaryStage.setScene(loginScene);
        primaryStage.show();
    }

    // ================= LOGIN SCENE =================
    private void createLoginScene() {

        GridPane grid = new GridPane();
        grid.setPadding(new Insets(20));
        grid.setHgap(10);
        grid.setVgap(10);

        Label userLbl = new Label("Username:");
        TextField userField = new TextField();

        Label passLbl = new Label("Password:");
        PasswordField passField = new PasswordField();

        Button loginBtn = new Button("Login");
        Label msg = new Label();

        grid.add(userLbl, 0, 0);
        grid.add(userField, 1, 0);
        grid.add(passLbl, 0, 1);
        grid.add(passField, 1, 1);
        grid.add(loginBtn, 1, 2);
        grid.add(msg, 1, 3);

        loginBtn.setOnAction(e -> {
            String u = userField.getText();
            String p = passField.getText();

            if(u.equals("admin") && p.equals("123456")) {
                showWelcomeStage(u);
                primaryStage.setScene(mainScene);
            } else {
                msg.setText("Wrong username or password!");
            }
        });

        loginScene = new Scene(grid, 300, 200);
    }

    // ================= WELCOME POPUP STAGE =================
    private void showWelcomeStage(String user) {
        Stage popup = new Stage();
        Label lbl = new Label("Welcome " + user + "!");
        StackPane pane = new StackPane(lbl);
        Scene scene = new Scene(pane, 200, 100);
        popup.setScene(scene);
        popup.show();
    }

    // ================= MAIN EMPLOYEE FORM SCENE =================
    private void createMainScene() {

        GridPane form = new GridPane();
        form.setPadding(new Insets(20));
        form.setHgap(10);
        form.setVgap(10);

        TextField nameField = new TextField();
        TextField idField = new TextField();
        TextField emailField = new TextField();
        TextField phoneField = new TextField();
        TextField addressField = new TextField();

        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        ToggleGroup genderGroup = new ToggleGroup();
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        male.setSelected(true);

        ChoiceBox<String> deptBox = new ChoiceBox<>();
        deptBox.getItems().addAll("IT", "HR", "Finance", "Marketing");
        deptBox.setValue("IT");

        form.add(new Label("Name:"), 0, 0);
        form.add(nameField, 1, 0);
        form.add(new Label("ID:"), 0, 1);
        form.add(idField, 1, 1);
        form.add(new Label("Email:"), 0, 2);
        form.add(emailField, 1, 2);
        form.add(new Label("Phone:"), 0, 3);
        form.add(phoneField, 1, 3);
        form.add(new Label("Gender:"), 0, 4);
        form.add(new HBox(10, male, female), 1, 4);
        form.add(new Label("Department:"), 0, 5);
        form.add(deptBox, 1, 5);
        form.add(new Label("Address:"), 0, 6);
        form.add(addressField, 1, 6);

        Button addBtn = new Button("Add Employee");

        // ================= TABLE =================
        TableView<Employee> table = new TableView<>();

        TableColumn<Employee, String> nameCol = new TableColumn<>("Name");
        nameCol.setCellValueFactory(new PropertyValueFactory<>("name"));

        TableColumn<Employee, String> idCol = new TableColumn<>("ID");
        idCol.setCellValueFactory(new PropertyValueFactory<>("id"));

        TableColumn<Employee, String> emailCol = new TableColumn<>("Email");
        emailCol.setCellValueFactory(new PropertyValueFactory<>("email"));

        TableColumn<Employee, String> phoneCol = new TableColumn<>("Phone");
        phoneCol.setCellValueFactory(new PropertyValueFactory<>("phone"));

        TableColumn<Employee, String> genderCol = new TableColumn<>("Gender");
        genderCol.setCellValueFactory(new PropertyValueFactory<>("gender"));

        TableColumn<Employee, String> deptCol = new TableColumn<>("Department");
        deptCol.setCellValueFactory(new PropertyValueFactory<>("department"));

        TableColumn<Employee, String> addrCol = new TableColumn<>("Address");
        addrCol.setCellValueFactory(new PropertyValueFactory<>("address"));

        table.getColumns().addAll(nameCol, idCol, emailCol, phoneCol, genderCol, deptCol, addrCol);
        table.setItems(employeeList);

        addBtn.setOnAction(e -> {
            String gender = ((RadioButton)genderGroup.getSelectedToggle()).getText();
            employeeList.add(new Employee(
                    nameField.getText(),
                    idField.getText(),
                    emailField.getText(),
                    phoneField.getText(),
                    gender,
                    deptBox.getValue(),
                    addressField.getText()
            ));

            nameField.clear();
            idField.clear();
            emailField.clear();
            phoneField.clear();
            addressField.clear();
        });

        VBox layout = new VBox(15, form, addBtn, table);
        layout.setPadding(new Insets(20));

        mainScene = new Scene(layout, 800, 600);
    }

    public static void main(String[] args) {
        launch(args);
    }
}