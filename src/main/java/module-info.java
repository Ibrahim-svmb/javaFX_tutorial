module runtime.javafx_tutorial {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires org.kordamp.ikonli.javafx;
    requires org.kordamp.bootstrapfx.core;
    requires java.prefs;
    requires java.xml.bind;

    opens runtime.javafx_tutorial to javafx.fxml;
    opens runtime.javafx_tutorial.view to javafx.fxml;

    exports runtime.javafx_tutorial;
    opens runtime.javafx_tutorial.controller to javafx.fxml;
}