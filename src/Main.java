import java.sql.Connection;
import java.sql.PreparedStatement;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;
import javafx.scene.control.ToggleGroup;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        stage.setTitle("Employment Application");

        GridPane root = new GridPane();
        root.setPadding(new Insets(15));
        root.setHgap(10);
        root.setVgap(10);

        TextField fullName = new TextField();
        TextField address = new TextField();
        TextField contact = new TextField();
        TextField email = new TextField();
        TextField education = new TextField();

        ToggleGroup genderGroup = new ToggleGroup();
        RadioButton male = new RadioButton("Male");
        RadioButton female = new RadioButton("Female");
        RadioButton other = new RadioButton("Other");
        male.setToggleGroup(genderGroup);
        female.setToggleGroup(genderGroup);
        other.setToggleGroup(genderGroup);

        DatePicker dateAvailable = new DatePicker();

        TextField position = new TextField();
        TextField salary = new TextField();

        ToggleGroup authGroup = new ToggleGroup();
        RadioButton yesAuth = new RadioButton("Yes");
        RadioButton noAuth = new RadioButton("No");
        yesAuth.setToggleGroup(authGroup);
        noAuth.setToggleGroup(authGroup);

        ToggleGroup relativesGroup = new ToggleGroup();
        RadioButton yesRel = new RadioButton("Yes");
        RadioButton noRel = new RadioButton("No");
        yesRel.setToggleGroup(relativesGroup);
        noRel.setToggleGroup(relativesGroup);

        TextField explanation = new TextField();

        Button submitBtn = new Button("Submit");

        // Insert Handler
        submitBtn.setOnAction(e -> {
            try (Connection conn = DBConnection.getConnection()) {
                if (conn == null) {
                    showAlert(Alert.AlertType.ERROR, "DB Error", "Could not connect to the database. Check DBConnection settings.");
                    return;
                }

                String sql = "INSERT INTO applicants (full_name, address, contact, email, education, gender, " +
                        "date_available, desired_position, desired_salary, work_auth, relatives, explanation) " +
                        "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

                try (PreparedStatement ps = conn.prepareStatement(sql)) {
                    ps.setString(1, fullName.getText());
                    ps.setString(2, address.getText());
                    ps.setString(3, contact.getText());
                    ps.setString(4, email.getText());
                    ps.setString(5, education.getText());

                    RadioButton selectedGender = (RadioButton) genderGroup.getSelectedToggle();
                    ps.setString(6, selectedGender == null ? "" : selectedGender.getText());

                    ps.setString(7, dateAvailable.getValue() == null ? "" : dateAvailable.getValue().toString());
                    ps.setString(8, position.getText());
                    ps.setString(9, salary.getText());

                    RadioButton selectedAuth = (RadioButton) authGroup.getSelectedToggle();
                    ps.setString(10, selectedAuth == null ? "" : selectedAuth.getText());

                    RadioButton selectedRel = (RadioButton) relativesGroup.getSelectedToggle();
                    ps.setString(11, selectedRel == null ? "" : selectedRel.getText());

                    ps.setString(12, explanation.getText());

                    int rows = ps.executeUpdate();
                    if (rows > 0) {
                        showAlert(Alert.AlertType.INFORMATION, "Success", "Application Saved Successfully!");
                        clearForm(fullName, address, contact, email, education, genderGroup, dateAvailable, position, salary, authGroup, relativesGroup, explanation);
                    } else {
                        showAlert(Alert.AlertType.ERROR, "Insert Failed", "No rows were inserted.");
                    }
                }

            } catch (Exception ex) {
                showAlert(Alert.AlertType.ERROR, "Error", ex.getMessage());
            }
        });

        // Layout
        root.add(new Label("Full Name:"), 0, 0);         root.add(fullName, 1, 0);
        root.add(new Label("Current Address:"), 0, 1);   root.add(address, 1, 1);
        root.add(new Label("Contact Number:"), 0, 2);    root.add(contact, 1, 2);
        root.add(new Label("Email:"), 0, 3);             root.add(email, 1, 3);
        root.add(new Label("Education:"), 0, 4);         root.add(education, 1, 4);

        root.add(new Label("Gender:"), 0, 5);
        root.add(male, 1, 5);
        root.add(female, 1, 6);
        root.add(other, 1, 7);

        root.add(new Label("Date Available:"), 0, 8);    root.add(dateAvailable, 1, 8);
        root.add(new Label("Desired Position:"), 0, 9);  root.add(position, 1, 9);
        root.add(new Label("Desired Salary:"), 0, 10);   root.add(salary, 1, 10);

        root.add(new Label("Authorized to Work?" ),0,11);
        root.add(yesAuth,1,11); root.add(noAuth,1,12);

        root.add(new Label("Relatives Here?" ),0,13);
        root.add(yesRel,1,13); root.add(noRel,1,14);

        root.add(new Label("Explain:"),0,15);
        root.add(explanation,1,15);

        root.add(submitBtn,1,16);

        stage.setScene(new Scene(root, 600, 700));
        stage.show();
    }

    private void clearForm(TextField fullName, TextField address, TextField contact, TextField email, TextField education,
                           ToggleGroup genderGroup, DatePicker dateAvailable, TextField position, TextField salary,
                           ToggleGroup authGroup, ToggleGroup relativesGroup, TextField explanation) {
        fullName.clear();
        address.clear();
        contact.clear();
        email.clear();
        education.clear();
        genderGroup.selectToggle(null);
        dateAvailable.setValue(null);
        position.clear();
        salary.clear();
        authGroup.selectToggle(null);
        relativesGroup.selectToggle(null);
        explanation.clear();
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void main(String[] args) {
        launch(args);
    }
}