package seu.bd.edu.p_v1;

/**
 * Simple User model class - database er "users" table er akta row k
 * represent kore. Sudhu getter/setter ase, kono logic nai.
 */
public class User {

    private int id;
    private String email;
    private String password;
    private String role; // "ADMIN" ba "EMPLOYEE"
    private int employeeId; // Ei user ta kon employee tar sathe linked (Admin hole -1)

    public User() {
    }

    public User(int id, String email, String password, String role) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }
}
