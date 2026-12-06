module cl.duoc.playnow.examen_final {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;
    requires java.sql;

    opens cl.duoc.playnow.examen_final to javafx.fxml;
    exports cl.duoc.playnow.examen_final;

    opens cl.duoc.playnow.examen_final.controller to javafx.fxml;
    exports cl.duoc.playnow.examen_final.controller;

    opens cl.duoc.playnow.examen_final.model to javafx.fxml;
    exports cl.duoc.playnow.examen_final.model;
}