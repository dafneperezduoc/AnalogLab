module cl.duoc.analoglab {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.sql;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires net.synedra.validatorfx;
    requires mysql.connector.j;

    opens cl.duoc.analoglab.controller to javafx.fxml;
    exports cl.duoc.analoglab.config;
    exports cl.duoc.analoglab;
}
