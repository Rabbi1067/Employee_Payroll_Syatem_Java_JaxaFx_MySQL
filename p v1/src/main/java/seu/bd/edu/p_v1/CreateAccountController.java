package seu.bd.edu.p_v1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

public class CreateAccountController {

    @FXML private TextField employeeIdField;
    @FXML private Label nameValue;
    @FXML private Label emailValue;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;

    private final UserService userService = new UserService();

    // Employee ID diye khuje pawa employee ta ekhane rakha thakbe
    private Employee foundEmployee = null;

    // ===== "Find" button =====
    public void handleFindEmployee(ActionEvent actionEvent) {

        String idText = employeeIdField.getText().trim();

        if (idText.isEmpty()) {
            showAlert("Employee ID din!");
            return;
        }

        int employeeId;
        try {
            employeeId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            showAlert("Employee ID number hote hobe!");
            return;
        }

        foundEmployee = userService.getEmployeeById(employeeId);

        if (foundEmployee == null) {
            showAlert("Ei ID diye kono Employee paoa jai nai!");
            nameValue.setText("—");
            emailValue.setText("—");
            return;
        }

        // Age theke account thakle notun account create korte dibo na
        if (userService.isAccountAlreadyCreated(employeeId)) {
            showAlert("Ei Employee er account age thekei ache!");
            foundEmployee = null;
            nameValue.setText("—");
            emailValue.setText("—");
            return;
        }

        // Employee paoa gele Name + Email dekhiye dibo
        nameValue.setText(foundEmployee.getName());
        emailValue.setText(foundEmployee.getEmail());
    }

    // ===== "Create Account" button =====
    public void handleCreateAccount(ActionEvent actionEvent) {

        if (foundEmployee == null) {
            showAlert("Age Employee ID diye 'Find' e click korun!");
            return;
        }

        String password = passwordField.getText().trim();
        String confirmPassword = confirmPasswordField.getText().trim();

        if (password.isEmpty() || confirmPassword.isEmpty()) {
            showAlert("Password ar Confirm Password din!");
            return;
        }

        if (!password.equals(confirmPassword)) {
            showAlert("Password ar Confirm Password mile nai!");
            return;
        }

        boolean success = userService.createEmployeeAccount(
                foundEmployee.getId(),
                foundEmployee.getEmail(),
                password
        );

        if (success) {
            showInfo("Account create hoyeche! Ekhon Login korte parben.");
            HelloApplication.changeScene("home.fxml");
        } else {
            showAlert("Account create korte problem hoyeche!");
        }
    }

    // ===== Back button =====
    public void back(ActionEvent actionEvent) {
        HelloApplication.changeScene("home.fxml");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void showInfo(String message) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
