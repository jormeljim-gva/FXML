module org.example.fxml {
    requires javafx.controls;
    requires javafx.fxml;


    opens org.example.fxml to javafx.fxml;
    exports org.example.fxml;
}