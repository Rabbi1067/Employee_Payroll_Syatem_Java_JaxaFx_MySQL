package seu.bd.edu.p_v1;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class UserService {


    // LOGIN CHECK
    public User getLoggedInUser(String email, String password, String role) {

        User user = null;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM users WHERE email = ? AND password = ? AND role = ?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);
            ps.setString(3, role);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                user = new User();
                user.setId(rs.getInt("id"));
                user.setEmail(rs.getString("email"));
                user.setPassword(rs.getString("password"));
                user.setRole(rs.getString("role"));
                user.setEmployeeId(rs.getInt("employee_id")); // row na thakle 0 return kore
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return user;
    }


    // ============================================================
    //                  CREATE YOUR ACCOUNT (EMPLOYEE)
    // ============================================================

    // Employee ID diye employees table theke oi employee ta khuje ana
    public Employee getEmployeeById(int employeeId) {

        Employee emp = null;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM employees WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDesignation(rs.getString("designation"));
                emp.setCategory(rs.getString("category"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setPhone(rs.getString("phone"));
                emp.setEmail(rs.getString("email"));
                emp.setAddress(rs.getString("address"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return emp;
    }

    // Ei employee er jnne age theke kono account (users row) ache kina check
    public boolean isAccountAlreadyCreated(int employeeId) {

        boolean exists = false;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM users WHERE employee_id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                exists = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return exists;
    }

    // Notun employee account create (users table e save)
    public boolean createEmployeeAccount(int employeeId, String email, String password) {

        boolean success = false;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "INSERT INTO users (email, password, role, employee_id) VALUES (?, ?, 'EMPLOYEE', ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, email);
            ps.setString(2, password);
            ps.setInt(3, employeeId);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }


    // ============================================================
    //                DESIGNATION / CATEGORY / SALARY
    // ============================================================

    // Designation ComboBox e dekhanor jnne shob designation ana
    public List<String> getDesignations() {

        List<String> designations = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT DISTINCT designation FROM salary_structure";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                designations.add(rs.getString("designation"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return designations;
    }

    //   category
    public List<String> getCategories(String designation) {

        List<String> categories = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT category FROM salary_structure WHERE designation = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, designation);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                categories.add(rs.getString("category"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return categories;
    }

    // Designation + Category diye Basic Salary ana (auto load korar jnne)
    public double getBasicSalary(String designation, String category) {

        double salary = 0.0;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT basic_salary FROM salary_structure WHERE designation = ? AND category = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, designation);
            ps.setString(2, category);

            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                salary = rs.getDouble("basic_salary");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return salary;
    }


    // ============================================================
    //                    EMPLOYEE - ADD / UPDATE / DELETE
    // ============================================================

    public boolean addEmployee(Employee emp) {

        boolean success = false;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "INSERT INTO employees (name, designation, category, basic_salary, phone, email, address) "
                    + "VALUES (?, ?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDesignation());
            ps.setString(3, emp.getCategory());
            ps.setDouble(4, emp.getBasicSalary());
            ps.setString(5, emp.getPhone());
            ps.setString(6, emp.getEmail());
            ps.setString(7, emp.getAddress());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }

    public boolean updateEmployee(Employee emp) {

        boolean success = false;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "UPDATE employees SET name = ?, designation = ?, category = ?, "
                    + "basic_salary = ?, phone = ?, email = ?, address = ? WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);

            ps.setString(1, emp.getName());
            ps.setString(2, emp.getDesignation());
            ps.setString(3, emp.getCategory());
            ps.setDouble(4, emp.getBasicSalary());
            ps.setString(5, emp.getPhone());
            ps.setString(6, emp.getEmail());
            ps.setString(7, emp.getAddress());
            ps.setInt(8, emp.getId());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }

    public boolean deleteEmployee(int id) {

        boolean success = false;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "DELETE FROM employees WHERE id = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, id);

            int rows = ps.executeUpdate();
            if (rows > 0) {
                success = true;
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return success;
    }


    // ============================================================
    //                    EMPLOYEE - VIEW / SEARCH
    // ============================================================

    // Table a all employee show korer jnne
    public List<Employee> getAllEmployees() {

        List<Employee> employeeList = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM employees";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDesignation(rs.getString("designation"));
                emp.setCategory(rs.getString("category"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setPhone(rs.getString("phone"));
                emp.setEmail(rs.getString("email"));
                emp.setAddress(rs.getString("address"));

                employeeList.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employeeList;
    }

    // Name ba ID diye search/filter kora employee list
    public List<Employee> searchEmployees(String keyword) {

        List<Employee> employeeList = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM employees WHERE name LIKE ? OR id LIKE ?";
            PreparedStatement ps = conn.prepareStatement(query);

            String searchText = "%" + keyword + "%";
            ps.setString(1, searchText);
            ps.setString(2, searchText);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Employee emp = new Employee();
                emp.setId(rs.getInt("id"));
                emp.setName(rs.getString("name"));
                emp.setDesignation(rs.getString("designation"));
                emp.setCategory(rs.getString("category"));
                emp.setBasicSalary(rs.getDouble("basic_salary"));
                emp.setPhone(rs.getString("phone"));
                emp.setEmail(rs.getString("email"));
                emp.setAddress(rs.getString("address"));

                employeeList.add(emp);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return employeeList;
    }


    // ============================================================
    //                         PAYROLL
    // ============================================================


    public String getPayrollStatus(int employeeId, String month) {

        String status = "Pending";

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT status FROM payroll WHERE employee_id = ? AND month = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);
            ps.setString(2, month);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                status = rs.getString("status");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return status;
    }

    // Employee er sob theke shesh (last) salary kobe paid hoyeche
    public String getLastPaidDate(int employeeId) {

        String lastDate = "—";

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT pay_date FROM payroll WHERE employee_id = ? ORDER BY pay_date DESC LIMIT 1";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                lastDate = rs.getString("pay_date");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return lastDate;
    }

    // Notun payroll save. Success hole notun generated Payroll ID return kore,
    // fail hole -1 return kore.
    public int savePayroll(Payroll p) {

        int generatedId = -1;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "INSERT INTO payroll (employee_id, month, basic_salary, net_salary, pay_date, status) "
                    + "VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(query, PreparedStatement.RETURN_GENERATED_KEYS);

            ps.setInt(1, p.getEmployeeId());
            ps.setString(2, p.getMonth());
            ps.setDouble(3, p.getBasicSalary());
            ps.setDouble(4, p.getNetSalary());
            ps.setString(5, p.getPayDate());
            ps.setString(6, p.getStatus());

            int rows = ps.executeUpdate();

            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    generatedId = keys.getInt(1);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return generatedId;
    }

    // Shob payroll history (table e dekhanor jnne)
    public List<Payroll> getAllPayrollHistory() {

        List<Payroll> list = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM payroll ORDER BY pay_date DESC";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Payroll p = new Payroll();
                p.setId(rs.getInt("id"));
                p.setEmployeeId(rs.getInt("employee_id"));
                p.setMonth(rs.getString("month"));
                p.setBasicSalary(rs.getDouble("basic_salary"));
                p.setNetSalary(rs.getDouble("net_salary"));
                p.setPayDate(rs.getString("pay_date"));
                p.setStatus(rs.getString("status"));

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // Ekta specific month diye payroll history filter
    public List<Payroll> getPayrollHistoryByMonth(String month) {

        List<Payroll> list = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM payroll WHERE month = ? ORDER BY pay_date DESC";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, month);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Payroll p = new Payroll();
                p.setId(rs.getInt("id"));
                p.setEmployeeId(rs.getInt("employee_id"));
                p.setMonth(rs.getString("month"));
                p.setBasicSalary(rs.getDouble("basic_salary"));
                p.setNetSalary(rs.getDouble("net_salary"));
                p.setPayDate(rs.getString("pay_date"));
                p.setStatus(rs.getString("status"));

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ============================================================
    //          SALARY & PAYSLIP (Employee Dashboard)
    // ============================================================

    //  month-er payroll
    public Payroll getPayrollByEmployeeAndMonth(int employeeId, String month) {

        Payroll payroll = null;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM payroll WHERE employee_id = ? AND month = ?";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);
            ps.setString(2, month);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                payroll = new Payroll();
                payroll.setId(rs.getInt("id"));
                payroll.setEmployeeId(rs.getInt("employee_id"));
                payroll.setMonth(rs.getString("month"));
                payroll.setBasicSalary(rs.getDouble("basic_salary"));
                payroll.setNetSalary(rs.getDouble("net_salary"));
                payroll.setPayDate(rs.getString("pay_date"));
                payroll.setStatus(rs.getString("status"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return payroll;
    }

    // Ekjon employee-r last 5 mash-er payroll history (payslip table-er jnne)
    public List<Payroll> getPayrollHistoryByEmployee(int employeeId) {

        List<Payroll> list = new ArrayList<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT * FROM payroll WHERE employee_id = ? ORDER BY pay_date DESC LIMIT 5";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, employeeId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Payroll p = new Payroll();
                p.setId(rs.getInt("id"));
                p.setEmployeeId(rs.getInt("employee_id"));
                p.setMonth(rs.getString("month"));
                p.setBasicSalary(rs.getDouble("basic_salary"));
                p.setNetSalary(rs.getDouble("net_salary"));
                p.setPayDate(rs.getString("pay_date"));
                p.setStatus(rs.getString("status"));

                list.add(p);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return list;
    }

    // ============================================================
    //                  ADMIN DASHBOARD
    // ============================================================


    // Total koyjon employee ache
    public int getTotalEmployees() {

        int count = 0;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT COUNT(*) FROM employees";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }


        // Total active employee (role=EMPLOYEE)
    public int getTotalEmployeeAccounts() {

        int count = 0;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT COUNT(*) FROM users WHERE role = 'EMPLOYEE'";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                count = rs.getInt(1);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return count;
    }

    // Ei month-e mot koto taka payroll paid hoyeche (top orange card-er jnne)
    public double getThisMonthPayrollTotal() {

        double total = 0.0;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String month = java.time.LocalDate.now().getMonth()
                    .getDisplayName(java.time.format.TextStyle.FULL, new java.util.Locale("en"));

            String query = "SELECT SUM(net_salary) as total FROM payroll WHERE month = ? AND status = 'Paid'";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setString(1, month);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }


    // Designation onujayi koyjon employee ache (Pie chart-er jnne)
    public java.util.Map<String, Integer> getDesignationCounts() {

        java.util.Map<String, Integer> map = new java.util.LinkedHashMap<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT designation, COUNT(*) as total FROM employees GROUP BY designation";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                map.put(rs.getString("designation"), rs.getInt("total"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

    // Month onujayi mot payroll (Bar chart / Monthly Payroll Trend-er jnne)
    public java.util.Map<String, Double> getMonthlyPayrollTrend() {

        java.util.Map<String, Double> map = new java.util.LinkedHashMap<>();

        try {
            Connection conn = ConnectionSingleton.getConnection();
            String query = "SELECT month, SUM(net_salary) as total FROM payroll "
                    + "WHERE status = 'Paid' GROUP BY month ORDER BY MIN(pay_date)";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                map.put(rs.getString("month"), rs.getDouble("total"));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return map;
    }

    // Ei bochor-e mot koto taka payroll paid hoyeche (Payroll Summary "This Year" card)
    public double getThisYearPayrollTotal() {

        double total = 0.0;

        try {
            Connection conn = ConnectionSingleton.getConnection();
            int year = java.time.LocalDate.now().getYear();

            String query = "SELECT SUM(net_salary) as total FROM payroll WHERE YEAR(pay_date) = ? AND status = 'Paid'";
            PreparedStatement ps = conn.prepareStatement(query);
            ps.setInt(1, year);

            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                total = rs.getDouble("total");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return total;
    }

}
