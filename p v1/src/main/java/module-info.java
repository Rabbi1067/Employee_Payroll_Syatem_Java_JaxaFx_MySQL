module seu.bd.edu.p_v1 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;


    opens seu.bd.edu.p_v1 to javafx.fxml;
    exports seu.bd.edu.p_v1;
}