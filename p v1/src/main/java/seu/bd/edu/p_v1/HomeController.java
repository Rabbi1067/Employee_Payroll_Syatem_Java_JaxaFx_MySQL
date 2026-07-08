package seu.bd.edu.p_v1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.PasswordField;
import javafx.scene.control.RadioButton;
import javafx.scene.control.TextField;

public class HomeController {

    @FXML
    private TextField emailField;

    @FXML
    private PasswordField passwordField;

    @FXML
    private RadioButton userRadio;

    @FXML
    private RadioButton adminRadio;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {
        userRadio.setSelected(true);
    }

    public void handleLogin(ActionEvent actionEvent) {

        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            showAlert("Email and Password diben please!");
            return;
        }

        String role = adminRadio.isSelected() ? "ADMIN" : "EMPLOYEE";
        User user = userService.getLoggedInUser(email, password, role);

        if (user != null) {
            if (role.equals("ADMIN")) {
                HelloApplication.changeScene("admin.fxml");
            } else {
                Session.currentEmployeeId = user.getEmployeeId();
                HelloApplication.changeScene("employee_dashboard.fxml");
            }
        } else {
            showAlert("Email, Password, or selected Role thik nai!");
        }
    }


    public void handleCreateAccount(ActionEvent actionEvent) {
        HelloApplication.changeScene("create_account.fxml");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Login Failed");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
