module Fall2025_SwapnilPatel {
	requires javafx.controls;
    requires javafx.fxml;
	requires java.sql;

    opens application to javafx.graphics, javafx.fxml;
    exports application;
}
