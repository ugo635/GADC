module com.me.gadc {
    requires javafx.controls;
    requires javafx.fxml;

    opens com.me.gadc to javafx.fxml;
    exports com.me.gadc;
}
