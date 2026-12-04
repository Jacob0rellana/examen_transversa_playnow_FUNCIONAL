module cl.duoc.playnow.examen_final {
    requires javafx.controls;
    requires javafx.fxml;

    requires org.controlsfx.controls;
    requires com.dlsc.formsfx;

    opens cl.duoc.playnow.examen_final to javafx.fxml;
    exports cl.duoc.playnow.examen_final;
}