package cl.duoc.playnow.examen_final;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class App extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(App.class.getResource("/cl/duoc/playnow/examen_final/view/consolas-view.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("PlayNow");
        stage.setScene(scene);
        stage.show();
    }
}