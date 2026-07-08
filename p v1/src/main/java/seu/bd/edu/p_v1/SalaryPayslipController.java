package seu.bd.edu.p_v1;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class SalaryPayslipController {

    // ===== Current Month Section =====
    @FXML private Label currentMonthLabel;
    @FXML private Label basicSalaryLabel;
    @FXML private Label statusLabel;
    @FXML private Label netSalaryLabel;

    // ===== History Table =====
    @FXML private TableView<Payroll> payslipHistoryTable;
    @FXML private TableColumn<Payroll, String> colMonth;
    @FXML private TableColumn<Payroll, Double> colBasic;
    @FXML private TableColumn<Payroll, Double> colNet;
    @FXML private TableColumn<Payroll, String> colStatus;
    @FXML private TableColumn<Payroll, Void> colOut;

    private final UserService userService = new UserService();

    private final int employeeId = Session.currentEmployeeId;

    @FXML
    public void initialize() {

        colMonth.setCellValueFactory(new PropertyValueFactory<>("month"));
        colBasic.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colNet.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        // Cashout / Locked button column
        addCashoutButtonColumn();

        loadCurrentMonthData();
        loadPayslipHistory();
    }

    // ===== Current Month Salary Details load =====
    private void loadCurrentMonthData() {

        Employee emp = userService.getEmployeeById(employeeId);
        if (emp == null) return;

        String currentMonth = LocalDate.now().getMonth()
                .getDisplayName(TextStyle.FULL, new Locale("en"));

        currentMonthLabel.setText(currentMonth);
        basicSalaryLabel.setText(String.valueOf(emp.getBasicSalary()));

        Payroll payroll = userService.getPayrollByEmployeeAndMonth(employeeId, currentMonth);

        if (payroll == null) {
            statusLabel.setText("⏳ Pending");
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #f39c12;");
            netSalaryLabel.setText("—");
        } else if (payroll.getStatus().equals("Paid")) {
            statusLabel.setText("✅ Paid");
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #27ae60;");
            netSalaryLabel.setText(String.valueOf(payroll.getNetSalary()));
        } else {
            statusLabel.setText("📦 " + payroll.getStatus());
            statusLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2980b9;");
            netSalaryLabel.setText(String.valueOf(payroll.getNetSalary()));
        }
    }

    // ===== Last 5 months payslip history load =====
    private void loadPayslipHistory() {
        List<Payroll> history = userService.getPayrollHistoryByEmployee(employeeId);
        payslipHistoryTable.setItems(FXCollections.observableArrayList(history));
    }

    // ===== Cashout / Locked button - table column e add kora =====
    private void addCashoutButtonColumn() {

        colOut.setCellFactory(param -> new TableCell<Payroll, Void>() {

            private final Button actionButton = new Button();

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);

                if (empty) {
                    setGraphic(null);
                    return;
                }

                Payroll payroll = getTableView().getItems().get(getIndex());

                if (payroll.getStatus().equals("Paid")) {
                    actionButton.setText("Cashout");
                    actionButton.setDisable(false);
                    actionButton.setStyle("-fx-background-color: #27ae60; -fx-text-fill: white; -fx-font-weight: bold;");
                    actionButton.setOnAction(e -> handleCashout(payroll));
                } else {
                    actionButton.setText("🔒 Locked");
                    actionButton.setDisable(true);
                    actionButton.setStyle("-fx-background-color: #bdc3c7; -fx-text-fill: white;");
                }

                setGraphic(actionButton);
            }
        });
    }

    // ===== Cashout button click hole ei method call hobe =====
    private void handleCashout(Payroll payroll) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Cashout Successful");
        alert.setHeaderText(null);
        alert.setContentText(payroll.getMonth() + " mash-er ৳" + payroll.getNetSalary() + " cashout kora hoyeche!");
        alert.showAndWait();
    }

    // ===== Back Button =====
    public void Back(ActionEvent actionEvent) {
        HelloApplication.changeScene("employee_dashboard.fxml");
    }
}