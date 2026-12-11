module com.me.gadc {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;

    opens com.me.gadc to javafx.fxml;
    exports com.me.gadc;
    exports com.me.gadc.observateurs;
    opens com.me.gadc.observateurs to javafx.fxml;
    exports com.me.gadc.modeles;
    opens com.me.gadc.modeles to javafx.fxml;
}
