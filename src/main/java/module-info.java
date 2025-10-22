module org.example.ampawnan {
    requires javafx.controls;
    requires javafx.fxml;

    requires com.dlsc.formsfx;

    opens org.example.ampawnan to javafx.fxml;
    exports org.example.ampawnan;
    exports org.example.ampawnan.Controller;
    opens org.example.ampawnan.Controller to javafx.fxml;
}