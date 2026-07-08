package seu.bd.edu.p_v1;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class EmployeeDashboardController {

    @FXML private Label pageTitle;
    @FXML private Label dateLabel;

    @FXML private Label designationValue;
    @FXML private Label basicSalaryValue;

    @FXML private Label empIdValue;
    @FXML private Label nameValue;
    @FXML private Label phoneValue;
    @FXML private Label emailValue;
    @FXML private Label addressValue;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy");
        dateLabel.setText(LocalDate.now().format(formatter));

        loadEmployeeData();
    }

    private void loadEmployeeData() {

        int employeeId = Session.currentEmployeeId;

        if (employeeId <= 0) {
            showAlert("Login session paoa jai nai! Abar Login korun.");
            HelloApplication.changeScene("home.fxml");
            return;
        }

        Employee emp = userService.getEmployeeById(employeeId);

        if (emp == null) {
            showAlert("Employee data paoa jai nai!");
            return;
        }

        empIdValue.setText(String.valueOf(emp.getId()));
        nameValue.setText(emp.getName());
        phoneValue.setText(emp.getPhone());
        emailValue.setText(emp.getEmail());
        addressValue.setText(emp.getAddress());

        designationValue.setText(emp.getDesignation());
        basicSalaryValue.setText("৳" + emp.getBasicSalary());
    }

    // ===== Sidebar Buttons =====

    public void handleDashboard(ActionEvent actionEvent) {
        loadEmployeeData();
    }

    public void handleSalaryPayslip(ActionEvent actionEvent) {
        HelloApplication.changeScene("salary_payslip.fxml");
    }

    public void employeeProfileEvent(ActionEvent actionEvent) {
        showAlert("Profile page pore add kora hobe!");
    }

    public void logoutEvent(ActionEvent actionEvent) {
        Session.currentEmployeeId = -1; // Session clear
        HelloApplication.changeScene("home.fxml");
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }
}
