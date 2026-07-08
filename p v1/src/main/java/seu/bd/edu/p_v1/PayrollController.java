package seu.bd.edu.p_v1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PayrollController {

    // ===== Top form =====
    @FXML private ComboBox<String> employeeCombo;
    @FXML private TextField designationField;
    @FXML private TextField basicSalaryField;
    @FXML private ComboBox<String> monthCombo;
    @FXML private Label statusBadgeLabel;
    @FXML private Label lastPaidDateLabel;
    @FXML private TextField payrollIdField;

    // ===== Net salary + save =====
    @FXML private TextField netSalaryField;

    // ===== History section =====
    @FXML private ComboBox<String> filterMonthCombo;
    @FXML private Label totalPaidThisMonthLabel;
    @FXML private TextField search;

    // ===== Table =====
    @FXML private TableView<Payroll> payrollHistoryTable;
    @FXML private TableColumn<Payroll, Integer> colId;
    @FXML private TableColumn<Payroll, Integer> colPay;
    @FXML private TableColumn<Payroll, String> colMonth;
    @FXML private TableColumn<Payroll, Double> colBasic;
    @FXML private TableColumn<Payroll, Double> colNet;
    @FXML private TableColumn<Payroll, String> colDate;
    @FXML private TableColumn<Payroll, String> colStatus;

    private final UserService userService = new UserService();

    // Currently selected employee's real id number
    private int selectedEmployeeId = -1;

    @FXML
    public void initialize() {

        colId.setCellValueFactory(new PropertyValueFactory<>("employeeId"));
        colPay.setCellValueFactory(new PropertyValueFactory<>("id"));
        colMonth.setCellValueFactory(new PropertyValueFactory<>("month"));
        colBasic.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colNet.setCellValueFactory(new PropertyValueFactory<>("netSalary"));
        colDate.setCellValueFactory(new PropertyValueFactory<>("payDate"));
        colStatus.setCellValueFactory(new PropertyValueFactory<>("status"));

        ObservableList<String> months = FXCollections.observableArrayList(
                "January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"
        );
        monthCombo.setItems(months);
        filterMonthCombo.setItems(months);

        loadEmployeeCombo();

        loadPayrollHistory();

        monthCombo.valueProperty().addListener((obs, oldVal, newVal) -> updateStatusBadge());

        search.textProperty().addListener((obs, oldVal, newVal) -> filterHistoryBySearch(newVal));
    }

    // Employee combo te shob employee bosano
    private void loadEmployeeCombo() {
        List<Employee> employees = userService.getAllEmployees();
        ObservableList<String> items = FXCollections.observableArrayList();

        for (Employee emp : employees) {
            items.add(emp.getId() + " - " + emp.getName());
        }

        employeeCombo.setItems(items);
    }

    // ===== Employee select korle designation, salary, status, last paid date load =====
    public void handleEmployeeSelect(ActionEvent actionEvent) {

        String selected = employeeCombo.getValue();
        if (selected == null || !selected.contains(" - ")) {
            return;
        }

        selectedEmployeeId = Integer.parseInt(selected.split(" - ")[0].trim());

        List<Employee> employees = userService.getAllEmployees();
        for (Employee emp : employees) {
            if (emp.getId() == selectedEmployeeId) {
                designationField.setText(emp.getDesignation());
                basicSalaryField.setText(String.valueOf(emp.getBasicSalary()));
                netSalaryField.setText(String.valueOf(emp.getBasicSalary()));
                break;
            }
        }

        lastPaidDateLabel.setText(userService.getLastPaidDate(selectedEmployeeId));
        updateStatusBadge();
    }

    // ===== Status Badge update (Pending / Processed / Paid) =====
    private void updateStatusBadge() {

        String month = monthCombo.getValue();

        if (selectedEmployeeId == -1 || month == null) {
            statusBadgeLabel.setText("⏳ Pending");
            statusBadgeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #f39c12;");
            return;
        }

        String status = userService.getPayrollStatus(selectedEmployeeId, month);

        if (status.equals("Pending")) {
            statusBadgeLabel.setText("⏳ Pending");
            statusBadgeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #f39c12;");

        } else if (status.equals("Processed")) {
            statusBadgeLabel.setText("📦 Processed (Not Collected Yet)");
            statusBadgeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #2980b9;");

        } else { // "Paid"
            statusBadgeLabel.setText("✅ Paid");
            statusBadgeLabel.setStyle("-fx-font-weight: bold; -fx-text-fill: #27ae60;");
        }
    }

    // ===== Save Payroll =====
    public void handleSavePayroll(ActionEvent actionEvent) {

        String month = monthCombo.getValue();

        if (selectedEmployeeId == -1 || month == null) {
            showAlert("Employee ar Month select korun!");
            return;
        }

        // Age theke ei month er payroll thakle abar save kora jabe na
        String currentStatus = userService.getPayrollStatus(selectedEmployeeId, month);
        if (!currentStatus.equals("Pending")) {
            showAlert("Ei employee er " + month + " mash er payroll age thekei \"" + currentStatus + "\" ache!");
            return;
        }

        Payroll payroll = new Payroll();
        payroll.setEmployeeId(selectedEmployeeId);
        payroll.setMonth(month);
        payroll.setBasicSalary(Double.parseDouble(basicSalaryField.getText()));
        payroll.setNetSalary(Double.parseDouble(netSalaryField.getText()));
        payroll.setPayDate(LocalDate.now().toString());

        payroll.setStatus("Paid");

        int newId = userService.savePayroll(payroll);

        if (newId > 0) {
            payrollIdField.setText(String.valueOf(newId));
            showInfo("Payroll saved and marked as Paid!");
            loadPayrollHistory();
            updateStatusBadge();
        } else {
            showAlert("Payroll save korte problem hoyeche!");
        }
    }

    // ===== Filter by Month (History Table) =====
    public void handleFilterByMonth(ActionEvent actionEvent) {

        String month = filterMonthCombo.getValue();
        List<Payroll> list;

        if (month == null) {
            list = userService.getAllPayrollHistory();
        } else {
            list = userService.getPayrollHistoryByMonth(month);
        }

        payrollHistoryTable.setItems(FXCollections.observableArrayList(list));
        updateTotalPaid(list);
    }

    // ===== Back Button =====
    public void back(ActionEvent actionEvent) {
        HelloApplication.changeScene("admin.fxml");
    }

    // ================= HELPER METHODS =================

    private void loadPayrollHistory() {
        List<Payroll> list = userService.getAllPayrollHistory();
        payrollHistoryTable.setItems(FXCollections.observableArrayList(list));
        updateTotalPaid(list);
    }

    private void updateTotalPaid(List<Payroll> list) {
        double total = 0.0;

        for (Payroll p : list) {
            if (p.getStatus().equals("Paid")) {
                total += p.getNetSalary();
            }
        }

        totalPaidThisMonthLabel.setText("৳" + total);
    }

    private void filterHistoryBySearch(String keyword) {

        if (keyword == null || keyword.trim().isEmpty()) {
            loadPayrollHistory();
            return;
        }

        String key = keyword.trim().toLowerCase();

        List<Employee> employees = userService.getAllEmployees();
        List<Integer> matchedIds = new ArrayList<>();

        for (Employee emp : employees) {
            if (emp.getName().toLowerCase().contains(key)) {
                matchedIds.add(emp.getId());
            }
        }

        List<Payroll> all = userService.getAllPayrollHistory();
        List<Payroll> filtered = new ArrayList<>();

        for (Payroll p : all) {
            boolean idMatches = String.valueOf(p.getEmployeeId()).contains(key);
            boolean nameMatches = matchedIds.contains(p.getEmployeeId());

            if (idMatches || nameMatches) {
                filtered.add(p);
            }
        }

        payrollHistoryTable.setItems(FXCollections.observableArrayList(filtered));
        updateTotalPaid(filtered);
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
