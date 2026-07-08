package seu.bd.edu.p_v1;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.List;

public class EmployeeController {

    @FXML private TextField employeeIdField;
    @FXML private TextField nameField;
    @FXML private ComboBox<String> designationCombo;
    @FXML private ComboBox<String> categoryCombo;
    @FXML private TextField basicSalaryField;
    @FXML private TextField phoneField;
    @FXML private TextField emailField;
    @FXML private TextField addressField;

    @FXML private TextField searchField;

    // ===== Table =====
    @FXML private TableView<Employee> employeeTable;
    @FXML private TableColumn<Employee, Integer> colId;
    @FXML private TableColumn<Employee, String> colName;
    @FXML private TableColumn<Employee, String> colDesignation;
    @FXML private TableColumn<Employee, String> colCategory;
    @FXML private TableColumn<Employee, Double> colSalary;
    @FXML private TableColumn<Employee, String> colPhone;

    private final UserService userService = new UserService();

    @FXML
    public void initialize() {

        // Table column -> Employee class er getter er sathe map kora
        colId.setCellValueFactory(new PropertyValueFactory<>("id"));
        colName.setCellValueFactory(new PropertyValueFactory<>("name"));
        colDesignation.setCellValueFactory(new PropertyValueFactory<>("designation"));
        colCategory.setCellValueFactory(new PropertyValueFactory<>("category"));
        colSalary.setCellValueFactory(new PropertyValueFactory<>("basicSalary"));
        colPhone.setCellValueFactory(new PropertyValueFactory<>("phone"));

        // Designation ComboBox e shob designation load
        designationCombo.setItems(FXCollections.observableArrayList(userService.getDesignations()));

        loadAllEmployees();

        // Table er ekta row click korle form e data bose jabe (Update/Delete korar jnne)
        employeeTable.setOnMouseClicked(event -> {
            Employee selected = employeeTable.getSelectionModel().getSelectedItem();
            if (selected != null) {
                fillForm(selected);
            }
        });

        // Search field e jekono kisu likhle live filter hobe
        searchField.textProperty().addListener((obs, oldValue, newValue) -> {
            if (newValue == null || newValue.trim().isEmpty()) {
                loadAllEmployees();
            } else {
                List<Employee> result = userService.searchEmployees(newValue.trim());
                employeeTable.setItems(FXCollections.observableArrayList(result));
            }
        });
    }

    // Designation combo
    public void handleDesignationSelect(ActionEvent actionEvent) {

        String designation = designationCombo.getValue();

        if (designation != null) {
            List<String> categories = userService.getCategories(designation);
            categoryCombo.setItems(FXCollections.observableArrayList(categories));
        }

        String category = categoryCombo.getValue();

        // Duitai select kora thakle Basic Salary auto load hobe
        if (designation != null && category != null) {
            double salary = userService.getBasicSalary(designation, category);
            basicSalaryField.setText(String.valueOf(salary));
        }
    }

    // ===== ADD =====
    public void handleAddEmployee(ActionEvent actionEvent) {

        if (!isFormValid()) return;

        Employee emp = buildEmployeeFromForm();

        if (userService.addEmployee(emp)) {
            showInfo("Employee added successfully!");
            loadAllEmployees();
        } else {
            showAlert("Employee add korte problem hoyeche!");
        }
    }

    // ===== UPDATE =====
    public void handleUpdateEmployee(ActionEvent actionEvent) {

        if (employeeIdField.getText().isEmpty()) {
            showAlert("Age table theke ekta employee select korun!");
            return;
        }

        if (!isFormValid()) return;

        Employee emp = buildEmployeeFromForm();
        emp.setId(Integer.parseInt(employeeIdField.getText()));

        if (userService.updateEmployee(emp)) {
            showInfo("Employee updated successfully!");
            loadAllEmployees();
        } else {
            showAlert("Employee update korte problem hoyeche!");
        }
    }

    // ===== DELETE =====
    public void handleDeleteEmployee(ActionEvent actionEvent) {

        if (employeeIdField.getText().isEmpty()) {
            showAlert("Age table theke ekta employee select korun!");
            return;
        }

        int id = Integer.parseInt(employeeIdField.getText());

        if (userService.deleteEmployee(id)) {
            showInfo("Employee deleted successfully!");
            loadAllEmployees();
        } else {
            showAlert("Employee delete korte problem hoyeche!");
        }
    }

    // ===== BACK =====
    public void Back(ActionEvent actionEvent) {
        HelloApplication.changeScene("admin.fxml");
    }

    // ================= HELPER METHODS =================

    private void loadAllEmployees() {
        List<Employee> employees = userService.getAllEmployees();
        ObservableList<Employee> data = FXCollections.observableArrayList(employees);
        employeeTable.setItems(data);
    }

    private void fillForm(Employee emp) {
        employeeIdField.setText(String.valueOf(emp.getId()));
        nameField.setText(emp.getName());
        designationCombo.setValue(emp.getDesignation());
        categoryCombo.setItems(FXCollections.observableArrayList(userService.getCategories(emp.getDesignation())));
        categoryCombo.setValue(emp.getCategory());
        basicSalaryField.setText(String.valueOf(emp.getBasicSalary()));
        phoneField.setText(emp.getPhone());
        emailField.setText(emp.getEmail());
        addressField.setText(emp.getAddress());
    }

    private Employee buildEmployeeFromForm() {
        Employee emp = new Employee();
        emp.setName(nameField.getText().trim());
        emp.setDesignation(designationCombo.getValue());
        emp.setCategory(categoryCombo.getValue());
        emp.setBasicSalary(Double.parseDouble(basicSalaryField.getText().trim()));
        emp.setPhone(phoneField.getText().trim());
        emp.setEmail(emailField.getText().trim());
        emp.setAddress(addressField.getText().trim());
        return emp;
    }

    private boolean isFormValid() {
        if (nameField.getText().trim().isEmpty()
                || designationCombo.getValue() == null
                || categoryCombo.getValue() == null
                || basicSalaryField.getText().trim().isEmpty()) {
            showAlert("Name, Designation, Category, Basic Salary - sob field fill up korun!");
            return false;
        }
        return true;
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
