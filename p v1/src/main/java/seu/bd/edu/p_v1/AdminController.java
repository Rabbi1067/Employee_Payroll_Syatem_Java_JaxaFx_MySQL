package seu.bd.edu.p_v1;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.chart.BarChart;
import javafx.scene.chart.PieChart;
import javafx.scene.chart.XYChart;
import javafx.scene.control.Label;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Map;

public class AdminController {

    // ===== Top Bar =====
    @FXML private Label dateLabel;

    // ===== Stat Cards =====
    @FXML private Label toralEm;
    @FXML private Label availableEm;
    @FXML private Label monthlyRevenueValue;

    // ===== Charts =====
    @FXML private PieChart employeeOverviewChart;
    @FXML private BarChart<String, Number> occupancyChart;

    // ===== Payroll Summary =====
    @FXML private Label yearRevenue;
    @FXML private Label avgDailyRevenue;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {

        dateLabel.setText(LocalDate.now().format(DateTimeFormatter.ofPattern("dd MMM yyyy")));

        loadStatCards();
        loadEmployeeOverviewChart();
        loadPayrollTrendChart();
        loadPayrollSummary();
    }

    // ===== Total Employee + Active Employee + This Month Payroll =====
    private void loadStatCards() {

        int totalEmployees = userService.getTotalEmployees();
        int totalAccounts = userService.getTotalEmployeeAccounts();
        double thisMonthPayroll = userService.getThisMonthPayrollTotal();

        toralEm.setText(String.valueOf(totalEmployees));
        availableEm.setText(String.valueOf(totalAccounts));
        monthlyRevenueValue.setText("৳" + thisMonthPayroll);
    }

    // ===== Employee Overview Pie Chart (Designation onujay) =====
    private void loadEmployeeOverviewChart() {

        Map<String, Integer> designationCounts = userService.getDesignationCounts();

        PieChart.Data[] dataArray = designationCounts.entrySet().stream()
                .map(entry -> new PieChart.Data(entry.getKey() + " (" + entry.getValue() + ")", entry.getValue()))
                .toArray(PieChart.Data[]::new);

        employeeOverviewChart.setData(FXCollections.observableArrayList(dataArray));
    }

    // ===== Monthly Payroll Trend Bar Chart =====
    private void loadPayrollTrendChart() {

        Map<String, Double> monthlyTotals = userService.getMonthlyPayrollTrend();

        XYChart.Series<String, Number> series = new XYChart.Series<>();

        for (Map.Entry<String, Double> entry : monthlyTotals.entrySet()) {
            series.getData().add(new XYChart.Data<>(entry.getKey(), entry.getValue()));
        }

        occupancyChart.getData().clear();
        occupancyChart.getData().add(series);
    }

    // ===== Payroll Summary (This Year + Avg/Day) =====
    private void loadPayrollSummary() {

        double yearTotal = userService.getThisYearPayrollTotal();
        int dayOfYear = LocalDate.now().getDayOfYear();
        double avgPerDay = dayOfYear == 0 ? 0 : yearTotal / dayOfYear;

        yearRevenue.setText("৳" + yearTotal);
        avgDailyRevenue.setText("৳" + Math.round(avgPerDay));
    }

    // ===== Sidebar Navigation =====
    public void handleEmployee(ActionEvent actionEvent) {
        HelloApplication.changeScene("AdminEmployee.fxml");
    }

    public void handlePayroll(ActionEvent actionEvent) {
        HelloApplication.changeScene("payRollAdmin.fxml");
    }

    public void adminProfileEvent(ActionEvent actionEvent) {
         showAlert("Profile page pore add kora hobe!");
    }
    public void logoutEvent(ActionEvent actionEvent) {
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
